package com.connor.client;

public class ModuleCategorySetting {

    private final String name;
    private ModuleCategory category;

    public ModuleCategorySetting(String name, ModuleCategory category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public ModuleCategory getCategory() {
        return category;
    }

    public void setCategory(ModuleCategory category) {
        this.category = category;
    }
}
