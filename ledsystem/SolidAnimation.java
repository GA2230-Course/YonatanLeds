package ledsystem;

import ledsystem.ledssim.LedStrip;

import java.awt.*;

public class SolidAnimation implements Animation {
    private Color color;
    public SolidAnimation(Color color) {
        this.color=color;
    }
    public void apply(LedStrip strip) {
        strip.setAll(color);
        strip.apply();
    }
}
