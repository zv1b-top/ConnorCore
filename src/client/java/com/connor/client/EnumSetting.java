package com.connor.client;

import java.util.Arrays;
import java.util.List;

public class EnumSetting extends Setting {

    private final List<String> options;
    private String value;

    public EnumSetting(String name, String defaultValue, String... options) {
        super(name);
        this.options = Arrays.asList(options);

        if (this.options.contains(defaultValue)) {
            this.value = defaultValue;
        } else if (!this.options.isEmpty()) {
            this.value = this.options.get(0);
        }
    }

    public String getValue() {
        return value;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setValue(String value) {
        if (options.contains(value)) {
            this.value = value;
        }
    }
}
