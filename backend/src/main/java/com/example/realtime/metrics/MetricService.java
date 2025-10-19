package com.example.realtime.metrics;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MetricService {

    private final MetricRepository repository;

    private final Set<SseEmitter> emitters = Collections.newSetFromMap(new ConcurrentHashMap<>());

    private final long heartbeatMs;

    public MetricService(MetricRepository repository,
                         @Value("${app.sse.heartbeat-ms:15000}") long heartbeatMs) {
        this.repository = repository;
        this.heartbeatMs = heartbeatMs;
    }

    public SseEmitter subscribe() {
        SseEmitter emitter = new SseEmitter(0L);
        emitters.add(emitter);

        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        emitter.onError(e -> emitters.remove(emitter));

        // Send initial heartbeat so client connects immediately
        try {
            emitter.send(SseEmitter.event().name("heartbeat").data(Instant.now().toEpochMilli()));
        } catch (IOException ignored) {}

        return emitter;
    }

    public void broadcast(Metric metric) {
        MetricDto dto = MetricDto.fromEntity(metric);
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event().name("metric").data(dto));
            } catch (IOException e) {
                emitter.complete();
                emitters.remove(emitter);
            }
        }
    }

    @Transactional
    public Metric saveNew(double value) {
        Metric saved = repository.save(new Metric(System.currentTimeMillis(), value));
        broadcast(saved);
        return saved;
    }

    public List<MetricDto> latest() {
        return repository.findTop100ByOrderByTimestampMsDesc().stream()
                .map(MetricDto::fromEntity)
                .toList();
    }
}
