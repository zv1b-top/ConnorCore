package com.connor.client;

public class ClientContext {

    private final ModuleManager moduleManager;
    private final SettingManager settingManager;
    private final ModuleCategoryManager categoryManager;
    private final SettingGroupManager settingGroupManager;
    private final ConfigManager configManager;
    private final ConfigProfileManager profileManager;

    public ClientContext() {
        moduleManager = new ModuleManager();
        settingManager = new SettingManager();
        categoryManager = new ModuleCategoryManager();
        settingGroupManager = new SettingGroupManager();
        configManager = new ConfigManager(moduleManager);
        profileManager = new ConfigProfileManager();
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }

    public SettingManager getSettingManager() {
        return settingManager;
    }

    public ModuleCategoryManager getCategoryManager() {
        return categoryManager;
    }

    public SettingGroupManager getSettingGroupManager() {
        return settingGroupManager;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public ConfigProfileManager getProfileManager() {
        return profileManager;
    }
}
