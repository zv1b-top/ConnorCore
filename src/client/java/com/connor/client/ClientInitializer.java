package com.connor.client;

public class ClientInitializer {

    private static ClientContext context;

    public static void initialize() {
        context = new ClientContext();

        ModuleRegistry.registerAll(context.getModuleManager());

        context.getConfigManager().load();
    }

    public static ClientContext getContext() {
        return context;
    }
}
