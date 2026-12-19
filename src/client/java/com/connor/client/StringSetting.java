package com.connor.client;

public class StringSetting {

    private final String name;
    private String value;

    public StringSetting(String name, String defaultValue) {
        this.name = name;
        this.value = defaultValue;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
