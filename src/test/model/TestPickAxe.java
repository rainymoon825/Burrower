package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.gameobject.Ore;


public class TestPickAxe {
    
    PickAxe testPickAxe;

    @BeforeEach
    void runBefore() {
        testPickAxe = new PickAxe();
    }

    @Test
    void testObtainOre() {
        assertEquals(0, testPickAxe.getDurability());
        testPickAxe.obtainOre(new Ore(Ore.Type.Copper));
        assertEquals(1, testPickAxe.getDurability());
        testPickAxe.obtainOre(new Ore(Ore.Type.Iron));
        assertEquals(4, testPickAxe.getDurability());
        testPickAxe.obtainOre(new Ore(Ore.Type.Steel));
        assertEquals(9, testPickAxe.getDurability());
    }

    @Test
    void testUsePickAxe() {
        assertEquals(0, testPickAxe.getDurability());
        testPickAxe.obtainOre(new Ore(Ore.Type.Iron));
        assertEquals(3, testPickAxe.getDurability());
        testPickAxe.usePickAxe();
        assertEquals(2, testPickAxe.getDurability());
        testPickAxe.usePickAxe();
        assertEquals(1, testPickAxe.getDurability());
        testPickAxe.usePickAxe();
        assertEquals(0, testPickAxe.getDurability());
        testPickAxe.usePickAxe();
        assertEquals(0, testPickAxe.getDurability());
    }
}