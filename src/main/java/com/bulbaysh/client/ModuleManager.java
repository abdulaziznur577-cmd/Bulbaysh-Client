package com.bulbaysh.client;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new Module("Fullbright"));
        modules.add(new Module("Keystrokes"));
        modules.add(new Module("FPS Display"));
        modules.add(new Module("Coordinates"));
    }

    public List<Module> getModules() {
        return modules;
    }
}
