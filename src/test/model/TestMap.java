package model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;



public class TestMap {

    @Test
    void testRandomizeMapSizeX(){

        boolean gen80 = false;
        boolean gen100 = false;
        boolean gen120 = false;
        boolean otherValues = false;

        for (int i = 0; i < 30; i++){
            Map testMap = new Map();

            if (testMap.getMapX() == 80){
                gen80 = true;
            }
            else if (testMap.getMapX() == 100){
                gen100 = true;
            }
            else if (testMap.getMapX() == 120){
                gen120 = true;
            }
            else{
                otherValues = true;
            }
        }

        assertTrue(gen80 && gen100 && gen120);
        assertFalse(otherValues);
    }

    @Test
    void testRandomizeMapSizeY(){

        boolean gen50 = false;
        boolean gen70 = false;
        boolean gen90 = false;
        boolean otherValues = false;

        for (int i = 0; i < 30; i++){
            Map testMap = new Map();

            if (testMap.getMapY() == 50){
                gen50 = true;
            }
            else if (testMap.getMapY() == 70){
                gen70 = true;
            }
            else if (testMap.getMapY() == 90){
                gen90 = true;
            }
            else{
                otherValues = true;
            }
        }

        assertTrue(gen50 && gen70 && gen90);
        assertFalse(otherValues);
    }
}
