package com.example.realtime.metrics;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
public class DataGenerator {
    private static final Logger log = LoggerFactory.getLogger(DataGenerator.class);

    private final MetricService service;
    private final boolean enabled;

    public DataGenerator(MetricService service, @Value("${app.generator.enabled:true}") boolean enabled) {
        this.service = service;
        this.enabled = enabled;
    }

    @Scheduled(fixedRate = 1000)
    public void generate() {
        if (!enabled) {
            return;
        }
        double value = 50 + ThreadLocalRandom.current().nextDouble(-10, 10);
        service.saveNew(value);
    }
}
