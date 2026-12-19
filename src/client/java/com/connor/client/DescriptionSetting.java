package com.connor.client;

public class DescriptionSetting {

    private final String name;
    private String description;

    public DescriptionSetting(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
