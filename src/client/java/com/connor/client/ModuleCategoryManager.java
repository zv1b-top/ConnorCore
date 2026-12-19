package com.connor.client;

import java.util.ArrayList;
import java.util.List;

public class ModuleCategoryManager {

    private final List<ModuleCategory> categories = new ArrayList<>();

    public ModuleCategoryManager() {
        categories.add(ModuleCategory.HUD);
        categories.add(ModuleCategory.VISUAL);
        categories.add(ModuleCategory.COMBAT);
        categories.add(ModuleCategory.MOVEMENT);
        categories.add(ModuleCategory.PLAYER);
        categories.add(ModuleCategory.MISC);
    }

    public List<ModuleCategory> getCategories() {
        return categories;
    }
}
