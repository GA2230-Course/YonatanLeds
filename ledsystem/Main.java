package ledsystem;

import java.awt.Color;
import ledsystem.ledssim.LedSim;
import ledsystem.utils.StopWatch;

interface Animation {
    void apply(LedSim ledSim);

    default boolean isFinished() {
        return false;
    }
}

class SolidAnimation implements Animation {
    private Color color;

    public SolidAnimation(Color color) {
        this.color = color;
    }

    @Override
    public void apply(LedSim ledSim) {
        ledSim.setAll(this.color);
        ledSim.apply();
    }
}

class BlinkAnimation implements Animation {
    private Color color1;
    private Color color2;
    private StopWatch stopWatch;
    private boolean showFirstColor;

    public BlinkAnimation(Color color1, Color color2) {
        this.color1 = color1;
        this.color2 = color2;
        this.stopWatch = new StopWatch();
        this.stopWatch.start();
        this.showFirstColor = true;
    }

    @Override
    public void apply(LedSim ledSim) {
        if (stopWatch.get() >= 2.0) {
            showFirstColor = !showFirstColor;
            stopWatch.start();
        }

        Color currentColor = showFirstColor ? color1 : color2;
        ledSim.setAll(currentColor);
        ledSim.apply();
    }
}

class TimedAnimation implements Animation {
    private Animation animation;
    private double maxDurationSeconds;
    private StopWatch stopWatch;
    private boolean isStarted;

    public TimedAnimation(Animation animation, double maxDurationSeconds) {
        this.animation = animation;
        this.maxDurationSeconds = maxDurationSeconds;
        this.stopWatch = new StopWatch();
        this.isStarted = false;
    }

    @Override
    public boolean isFinished() {
        return isStarted && stopWatch.get() >= maxDurationSeconds;
    }

    @Override
    public void apply(LedSim ledSim) {
        if (!isStarted) {
            stopWatch.start();
            isStarted = true;
        }

        if (stopWatch.get() < maxDurationSeconds) {
            animation.apply(ledSim);
        }
    }
}

class RainbowRowWaveAnimation implements Animation {
    private float offset = 0.0f;
    private float speed;
    private static final int LEDS_PER_ROW = 10;

    public RainbowRowWaveAnimation(float speed) {
        this.speed = speed;
    }

    @Override
    public void apply(LedSim ledSim) {
        offset += speed;
        if (offset > 1.0f) {
            offset = 0.0f;
        }

        int totalLeds = ledSim.getLedCount();
        int totalRows = totalLeds / LEDS_PER_ROW;

        for (int r = 0; r < totalRows; r++) {
            float hue = offset + ((float) r / totalRows);
            if (hue > 1.0f) {
                hue -= 1.0f;
            }

            Color color = Color.getHSBColor(hue, 1.0f, 1.0f);
            int start = r * LEDS_PER_ROW;
            int end = Math.min(start + LEDS_PER_ROW, totalLeds);

            ledSim.setRange(color, start, end);
        }
        ledSim.apply();
    }
}

class SequentialAnimationGroup implements Animation {
    private Animation[] animations;
    private int currentIndex = 0;

    public SequentialAnimationGroup(Animation... animations) {
        this.animations = animations;
    }

    @Override
    public void apply(LedSim ledSim) {
        if (currentIndex >= animations.length) {
            return;
        }

        Animation current = animations[currentIndex];
        current.apply(ledSim);

        if (current.isFinished()) {
            currentIndex++;
        }
    }

    @Override
    public boolean isFinished() {
        return currentIndex >= animations.length;
    }
}

class LedController {
    private LedSim ledSim;

    public LedController(LedSim ledSim) {
        this.ledSim = ledSim;
    }

    public void setAnimation(Animation animation) {
        animation.apply(this.ledSim);
    }
}

public class Main {
    public static void main(String[] args) {
        LedSim ledSim = LedSim.createRows(100);
        LedController controller = new LedController(ledSim);

        Animation redSolid = new TimedAnimation(new SolidAnimation(Color.RED), 3.0);
        Animation blink = new TimedAnimation(new BlinkAnimation(Color.BLUE, Color.YELLOW), 4.0);
        Animation wave = new TimedAnimation(new RainbowRowWaveAnimation(0.01f), 5.0);

        Animation sequence = new SequentialAnimationGroup(redSolid, blink, wave);

        while (true) {
            controller.setAnimation(sequence);

            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}