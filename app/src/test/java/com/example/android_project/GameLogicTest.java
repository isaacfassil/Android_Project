package com.example.android_project;

import org.junit.Test;
import static org.junit.Assert.*;

public class GameLogicTest {

    @Test
    public void testWin() {
        assertEquals("You Win! Computer chose Scissors", GameLogic.getResult("Rock", "Scissors"));
    }

    @Test
    public void testLose() {
        assertEquals("You Lose! Computer chose Paper", GameLogic.getResult("Rock", "Paper"));
    }

    @Test
    public void testDraw() {
        assertEquals("Draw! Computer chose Rock", GameLogic.getResult("Rock", "Rock"));
    }
}
