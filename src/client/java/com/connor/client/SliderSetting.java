package com.connor.client;

public class SliderSetting extends Setting {

    private double value;
    private final double min;
    private final double max;

    public SliderSetting(String name, double value, double min, double max) {
        super(name);
        this.min = min;
        this.max = max;
        setValue(value);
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
