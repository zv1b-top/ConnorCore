package com.connor.client;

public class RangeSetting {

    private final String name;
    private double minValue;
    private double maxValue;
    private final double minLimit;
    private final double maxLimit;

    public RangeSetting(String name, double minValue, double maxValue,
                        double minLimit, double maxLimit) {
        this.name = name;
        this.minLimit = minLimit;
        this.maxLimit = maxLimit;

        setRange(minValue, maxValue);
    }

    public String getName() {
        return name;
    }

    public double getMinValue() {
        return minValue;
    }

    public double getMaxValue() {
        return maxValue;
    }

    public void setRange(double minValue, double maxValue) {
        double min = Math.max(minLimit, Math.min(maxLimit, minValue));
        double max = Math.max(minLimit, Math.min(maxLimit, maxValue));

        this.minValue = Math.min(min, max);
        this.maxValue = Math.max(min, max);
    }
}
