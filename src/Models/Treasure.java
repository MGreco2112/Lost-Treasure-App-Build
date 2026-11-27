package Models;

import java.util.ArrayList;
import java.util.List;


public class Treasure {
    private int posX;
    private int posY;
    private int chestCount;
    private List<Chest> chestList;

    public Treasure(int posX, int posY, int chestCount) {
        this.posX = posX;
        this.posY = posY;
        this.chestCount = chestCount;
        chestList = new ArrayList<>();

    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getChestCount() {
        return chestCount;
    }

    public boolean chestExists(int index) {
        Chest testChest = chestList.get(index);

        if (testChest != null) {
            chestList.remove(testChest);
            return true;
        }

        return false;
    }

}
