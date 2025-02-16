package model;


import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.GameObject.Enemies.Spider;

public class TestSpider {
    
    Spider testSpider;

    @BeforeEach
    void runBefore() {
       testSpider = new Spider(0, 0);
    }

    @Test
    void testJump(){
        assertEquals(0, testSpider.getPosY());
        testSpider.jump("low");
        assertEquals(-5, testSpider.getPosY());
        testSpider.jump("high");
        assertEquals(-15, testSpider.getPosY());
        testSpider.jump("high");
        assertEquals(-25, testSpider.getPosY());
    }

    @Test
    void testTakeDamage(){
        assertEquals(3, testSpider.getHealth());
        assertEquals(1, testSpider.takeDamage(2));
        assertEquals(0,  testSpider.takeDamage(7));
    }
}