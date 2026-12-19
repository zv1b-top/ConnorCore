package com.connor.client;

public class ColorSetting {

    private final String name;
    private int color;

    public ColorSetting(String name, int defaultColor) {
        this.name = name;
        this.color = defaultColor;
    }

    public String getName() {
        return name;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }
}
