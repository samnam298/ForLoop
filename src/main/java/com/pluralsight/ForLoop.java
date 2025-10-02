package com.pluralsight;

public class ForLoop {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 10; i >= 1; i--) {
            // Print the current countdown value
            System.out.println(i);
            // Pause for one second
            Thread.sleep(1000);
        }
        System.out.println("Launch!");
    }
}
