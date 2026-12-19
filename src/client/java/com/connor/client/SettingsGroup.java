package com.connor.client;

import java.util.ArrayList;
import java.util.List;

public class SettingsGroup {

    private final String name;
    private final List<Setting> settings = new ArrayList<>();

    public SettingsGroup(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addSetting(Setting setting) {
        settings.add(setting);
    }

    public List<Setting> getSettings() {
        return settings;
    }
}
