package model;


import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.GameObject.Enemies.Spider;



public class TestSpider {
    
    Spider testSpider;

    @BeforeEach
    void runBefore() {
       testSpider = new Spider(5, 5);
    }

    @Test
    void testJump(){
        assertEquals(5, testSpider.getPosY());
        testSpider.jump("low");
        assertEquals(0, testSpider.getPosY());
        testSpider.jump("high");
        assertEquals(-10, testSpider.getPosY());
    }
}