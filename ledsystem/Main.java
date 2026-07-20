package ledsystem;

import java.awt.Color;
import ledsystem.ledssim.LedSim;
import ledsystem.utils.StopWatch;

interface Animation {
    void apply(LedSim ledSim);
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
        // get() מחזיר את הזמן בשניות שחלף מאז ה-start() האחרון
        if (stopWatch.get() >= 2.0) {
            showFirstColor = !showFirstColor;
            stopWatch.start(); // הפעלה מחדש של השעון לסיבוב הבא
        }

        Color currentColor = showFirstColor ? color1 : color2;
        ledSim.setAll(currentColor);
        ledSim.apply();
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

        Animation blink = new BlinkAnimation(Color.CYAN, Color.BLACK);

        while (true) {
            controller.setAnimation(blink);

            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}