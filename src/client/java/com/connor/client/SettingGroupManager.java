package com.connor.client;

import java.util.ArrayList;
import java.util.List;

public class SettingGroupManager {

    private final List<SettingsGroup> groups = new ArrayList<>();

    public void addGroup(SettingsGroup group) {
        groups.add(group);
    }

    public List<SettingsGroup> getGroups() {
        return groups;
    }

    public SettingsGroup getGroup(String name) {
        for (SettingsGroup group : groups) {
            if (group.getName().equalsIgnoreCase(name)) {
                return group;
            }
        }

        return null;
    }
}
