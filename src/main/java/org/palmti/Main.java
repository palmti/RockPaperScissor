package org.palmti;

import org.palmti.service.GameRunner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hi, this program runs Rock Paper Scissors");
        GameRunner gameRunner = new GameRunner();
        gameRunner.runSimulation();

    }

}