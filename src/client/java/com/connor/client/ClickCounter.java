package com.connor.client;

public class ClickCounter {

    private int clicks;

    public void registerClick() {
        clicks++;
    }

    public int getClicks() {
        return clicks;
    }

    public void reset() {
        clicks = 0;
    }
}
