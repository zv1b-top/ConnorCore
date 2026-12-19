package com.connor.client;

import java.util.List;

public class ModeSetting {

    private final String name;
    private final List<String> modes;
    private String value;

    public ModeSetting(String name, List<String> modes, String defaultValue) {
        this.name = name;
        this.modes = modes;

        if (modes.contains(defaultValue)) {
            this.value = defaultValue;
        } else if (!modes.isEmpty()) {
            this.value = modes.get(0);
        }
    }

    public String getName() {
        return name;
    }

    public List<String> getModes() {
        return modes;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        if (modes.contains(value)) {
            this.value = value;
        }
    }
}
