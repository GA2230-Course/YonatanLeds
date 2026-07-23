package ledsystem;

import java.awt.Color;

import ledsystem.ledssim.LedStrip;

public class Main {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        LedStrip strip = LedStrip.createRows(100);
        Animation solidAnimation = new SolidAnimation(Color.CYAN);
        solidAnimation.apply(strip);

        long totalRuntime = System.currentTimeMillis() - startTime;
        System.out.println("Program ended. Total runtime: " + totalRuntime + " ms");
    }
}
