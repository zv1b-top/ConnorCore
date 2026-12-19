package com.connor.client;

import java.util.LinkedHashMap;
import java.util.Map;

public class MultiBooleanSetting {

    private final String name;
    private final Map<String, Boolean> values = new LinkedHashMap<>();

    public MultiBooleanSetting(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addOption(String option, boolean defaultValue) {
        values.put(option, defaultValue);
    }

    public boolean getValue(String option) {
        return values.getOrDefault(option, false);
    }

    public void setValue(String option, boolean value) {
        if (values.containsKey(option)) {
            values.put(option, value);
        }
    }

    public Map<String, Boolean> getValues() {
        return new LinkedHashMap<>(values);
    }
}
