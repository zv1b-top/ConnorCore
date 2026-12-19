package com.connor.client;

public class ModuleRegistry {

    public static void registerAll(ModuleManager manager) {
        manager.register(new HudModule());
        manager.register(new NoFireOverlayModule());
        manager.register(new FPSModule());
        manager.register(new CoordinatesModule());
        manager.register(new CPSModule());
        manager.register(new KeystrokesModule());
        manager.register(new ArmorHUDModule());

        manager.register(new AutoEatModule());
        manager.register(new AutoTotemModule());
        manager.register(new AutoCommandModule());

        manager.register(new KillAuraModule());
        manager.register(new AimAssistModule());

        manager.register(new FPSBoosterModule());
        manager.register(new MovementModule());
        manager.register(new VisualModule());
        manager.register(new PlayerModule());
        manager.register(new MiscModule());
    }
}
