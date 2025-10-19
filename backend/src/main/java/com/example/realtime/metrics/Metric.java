package com.example.realtime.metrics;

import jakarta.persistence.*;

@Entity
@Table(name = "metric", indexes = {
        @Index(name = "idx_metric_ts", columnList = "timestampMs")
})
public class Metric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private long timestampMs;

    @Column(nullable = false)
    private double value;

    public Metric() {
    }

    public Metric(long timestampMs, double value) {
        this.timestampMs = timestampMs;
        this.value = value;
    }

    public Long getId() {
        return id;
    }

    public long getTimestampMs() {
        return timestampMs;
    }

    public void setTimestampMs(long timestampMs) {
        this.timestampMs = timestampMs;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }
}
