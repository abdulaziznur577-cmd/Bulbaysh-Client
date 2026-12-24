
package com.bulbaysh.client;

public class ClientModule {
    private final String name;
    private boolean enabled;

    public ClientModule(String name) {
        this.name = name;
        this.enabled = false;
    }

    public String getName() {
        return name;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        enabled = !enabled;
    }
}
