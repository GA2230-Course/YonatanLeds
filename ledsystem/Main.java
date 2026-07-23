package ledsystem;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import ledsystem.ledssim.LedStrip;

interface Animation {
    void apply(LedStrip strip);
}

class SolidAnimation implements Animation {
    private final Color color;

    public SolidAnimation(Color color) {
        this.color = color;
    }

    @Override
    public void apply(LedStrip strip) {
        if (strip != null && color != null) {
            strip.setAll(color);
            strip.apply();
        }
    }
}

class LedController {
    private final LedStrip strip;
    private final List<Animation> animations = new ArrayList<>();

    public LedController(int stripLength) {
        this.strip = LedStrip.createRows(stripLength);
    }

    public void addAnimation(Animation animation) {
        if (animation != null) {
            this.animations.add(animation);
        }
    }

    public void play() {
        if (strip == null) {
            return;
        }

        for (Animation animation : animations) {
            if (animation != null) {
                animation.apply(strip);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        LedController controller = new LedController(100);

        Animation solidCyan = new SolidAnimation(Color.CYAN);
        controller.addAnimation(solidCyan);

        controller.play();
    }
}