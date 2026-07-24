package ledsystem;

import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        LedController controller = new LedController(100);

        Animation solidRed = new SolidAnimation(Color.RED);
        controller.addAnimation(solidRed);

        controller.play();
    }
}