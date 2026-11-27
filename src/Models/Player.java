package Models;

public class Player {
    private final int id;
    private final Boat boat;
    private int money;
    private int chestCount;
    private int chestsInHold;
    private int air;
    private int depth;

    public Player(int id, int startingPoint) {
        this.id = id;
        this.boat = createBoat(id, startingPoint);
        money = 150_000;
        chestCount = 0;
        chestsInHold = 0;
        air = 0;
        depth = -1;
    }

    public int getId() {
        return id;
    }

    public Boat getBoat() {
        return boat;
    }

    public int getMoney() {
        return money;
    }

    public int getChestCount() {
        return chestCount;
    }

    public int getAir() {
        return air;
    }

    public int getDepth() {
        return depth;
    }

    public void addMoney(int newVal) {
        money += newVal;
    }

    public void fillAirTank() {
        air = 12;
    }

    public void emptyAirTank() {
        air = 0;
    }

    public void addDepth(int nextDepth) {
        depth += (depth - nextDepth); //todo validate this math
    }

    public void forceSurface() {
        depth = -1;
        air = 0;
        chestCount = 0;
    }

    public void addChest(int addedVal) {
        chestCount += addedVal;
    }

    public void moveChestsToHold() {
        chestsInHold += chestCount;
        chestCount = 0;
    }

    private Boat createBoat(int id, int startingPort) {
        String color = "";
        int[] location = new int[3];

        switch (id) {
            case 0 -> {color = "Red";}
            case 1 -> {color = "White";}
            case 2 -> {color = "Green";}
            case 3 -> {color = "Yellow";}
        }

        switch (startingPort) {
            case 1 -> location = new int[]{2, 7, 2};
            case 2 -> location = new int[]{1, 2, 6};
            case 3 -> location = new int[]{2, 8, 4};
            case 4 -> location = new int[]{2, 2, 2};
            case 5 -> location = new int[]{7, 7, 4};
            case 6 -> location = new int[]{7, 1, 3};
            case 7 -> location = new int[]{8, 6, 3};
            case 8 -> location = new int[]{7, 2, 7};
        }

        return new Boat(color, location[0], location[1], location[2]);
    }
}
