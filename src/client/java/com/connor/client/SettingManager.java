package com.connor.client;

import java.util.ArrayList;
import java.util.List;

public class SettingManager {

    private final List<Object> settings = new ArrayList<>();

    public void register(Object setting) {
        settings.add(setting);
    }

    public List<Object> getSettings() {
        return settings;
    }
}
