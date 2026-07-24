package ledsystem;

import java.util.ArrayList;
import java.util.List;

import ledsystem.ledssim.LedSim;
import ledsystem.ledssim.LedStrip;

public class LedController {
    private final LedStrip strip;
    private final List<Animation> animations = new ArrayList<>();

    public LedController(int stripLength) {
        this.strip = LedSim.createRows(stripLength);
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