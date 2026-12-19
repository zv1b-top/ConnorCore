package com.connor.client;

import java.util.ArrayList;
import java.util.List;

public class ConfigProfileManager {

    private final List<ConfigProfile> profiles = new ArrayList<>();
    private ConfigProfile activeProfile;

    public ConfigProfileManager() {
        ConfigProfile defaultProfile = new ConfigProfile("Default");
        profiles.add(defaultProfile);
        activeProfile = defaultProfile;
    }

    public void addProfile(ConfigProfile profile) {
        profiles.add(profile);
    }

    public List<ConfigProfile> getProfiles() {
        return profiles;
    }

    public ConfigProfile getActiveProfile() {
        return activeProfile;
    }

    public void setActiveProfile(ConfigProfile profile) {
        if (profiles.contains(profile)) {
            activeProfile = profile;
        }
    }
}
