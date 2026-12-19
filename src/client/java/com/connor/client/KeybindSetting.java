package com.connor.client;

public class KeybindSetting {

    private final String name;
    private int keyCode;

    public KeybindSetting(String name, int defaultKeyCode) {
        this.name = name;
        this.keyCode = defaultKeyCode;
    }

    public String getName() {
        return name;
    }

    public int getKeyCode() {
        return keyCode;
    }

    public void setKeyCode(int keyCode) {
        this.keyCode = keyCode;
    }
}
