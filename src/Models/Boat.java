package Models;

public class Boat {
//    image
    private final String color;
    private int posX;
    private int posY;
    private int posGrid;

    public Boat(String color, int posX, int posY, int posGrid) {
        this.color = color;
        this.posX = posX;
        this.posY = posY;
        this.posGrid = posGrid;
    }

    public String getColor() {
        return color;
    }

    public int[] getPosition() {
        return new int[] {posX, posY, posGrid};
    }

    public void setPosition(int[] position) {
        if (position.length != 3) {
            return;
        }

        posX = position[0];
        posY = position[1];
        posGrid = position[2];
    }
}
