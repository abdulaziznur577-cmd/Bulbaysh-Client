
package com.bulbaysh.client;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<ClientModule> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new ClientModule("Fullbright"));
        modules.add(new ClientModule("Keystrokes"));
        modules.add(new ClientModule("FPS Display"));
        modules.add(new ClientModule("Coordinates"));
    }

    public List<ClientModule> getModules() {
        return modules;
    }
}
