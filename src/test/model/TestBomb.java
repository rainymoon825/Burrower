package model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.gameobject.Bomb;


public class TestBomb {
    
    Bomb testBomb;

    @BeforeEach
    void runBefore() {
        testBomb = new Bomb();
    }

    // https://www.baeldung.com/java-timer-and-timertask
    @Test
    void testStartTimer() throws InterruptedException {
        testBomb.startTimer();

        Thread.sleep(4100);

        assertTrue(testBomb.getIsExploded());
    }
}