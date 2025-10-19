package com.example.realtime.metrics;

public class MetricDto {
    private long timestampMs;
    private double value;

    public MetricDto() {}

    public MetricDto(long timestampMs, double value) {
        this.timestampMs = timestampMs;
        this.value = value;
    }

    public static MetricDto fromEntity(Metric metric) {
        return new MetricDto(metric.getTimestampMs(), metric.getValue());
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
