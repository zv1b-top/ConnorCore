package com.connor.client;

public class NumberSetting {

    private final String name;
    private double value;
    private final double min;
    private final double max;

    public NumberSetting(String name, double value, double min, double max) {
        this.name = name;
        this.min = min;
        this.max = max;
        setValue(value);
    }

    public String getName() {
        return name;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = Math.max(min, Math.min(max, value));
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }
}
