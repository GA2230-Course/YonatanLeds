package ledsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import ledsystem.ledssim.LedStrip;

public class RandomAnimationGroup implements Animation {
    private final List<Animation> animations;
    private final Random random = new Random();

    public RandomAnimationGroup(Animation... animations) {
        this.animations = new ArrayList<>();
        if (animations != null) {
            for (Animation anim : animations) {
                if (anim != null) {
                    this.animations.add(anim);
                }
            }
        }
    }

    @Override
    public void apply(LedStrip strip) {
        if (strip == null || animations.isEmpty()) {
            return;
        }

        while (true) {
            int randomIndex = random.nextInt(animations.size());
            Animation chosenAnimation = animations.get(randomIndex);
            chosenAnimation.apply(strip);
        }
    }
}