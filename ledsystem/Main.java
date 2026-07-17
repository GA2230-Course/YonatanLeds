package ledsystem;

import java.awt.Color;
import ledsystem.ledssim.LedSim;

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
        long startTime = System.currentTimeMillis();

        LedSim ledSim = LedSim.createRows(100);
        LedController controller = new LedController(ledSim);

        Animation solidCyan = new SolidAnimation(Color.CYAN);
        controller.setAnimation(solidCyan);

        long totalRuntime = System.currentTimeMillis() - startTime;
        System.out.println("Program ended. Total runtime: " + totalRuntime + " ms");
    }
}