package model;

public class PickAxe {

    int durability;

    public PickAxe(){
        durability = 0;
    }

    public int getDurability() {
        return durability;
    }

    public void obtainOre(Ore ore){
        if (ore.getType() == Ore.Type.Copper){
            durability += 1;
        }
        else if (ore.getType() == Ore.Type.Iron){
            durability += 3;
        }
        else if (ore.getType() == Ore.Type.Steel){
            durability += 5;
        }
    }


}
