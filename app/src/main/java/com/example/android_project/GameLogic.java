package com.example.android_project;

import java.util.Random;

public class GameLogic {

    private static final String[] choices = {"Rock", "Paper", "Scissors"};

    public static String getResult(String userChoice, String computerChoice) {
        if (userChoice.equals(computerChoice)) {
            return "Draw! Computer chose " + computerChoice;
        } else if ((userChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
                (userChoice.equals("Paper") && computerChoice.equals("Rock")) ||
                (userChoice.equals("Scissors") && computerChoice.equals("Paper"))) {
            return "You Win! Computer chose " + computerChoice;
        } else {
            return "You Lose! Computer chose " + computerChoice;
        }
    }
}
