package Models;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Turn {
    private static Player activePlayer;
    private static Treasure gold;
    private static Treasure silver;
    private static int moveLimit;
    private static Board board;

    public static void setActivePlayer(Player player) {
        activePlayer = player;
    }
    public void setBoard(Board newBoard) { board = newBoard; }

    public static Player getActivePlayer() {
        if (activePlayer != null) {
            return activePlayer;
        } else {
            return null;
        }
    }

    public static void setGold(Treasure newGold) {
        gold = newGold;
    }

    public static void setSilver(Treasure newSilver) {
        silver = newSilver;
    }

    public static Treasure getGold() {
        if (gold != null) {
            return gold;
        } else {
            return null;
        }
    }

    public static Treasure getSilver() {
        if (silver != null) {
            return silver;
        } else {
            return null;
        }
    }

    public static void setMoveLimit(int newLimit) {
        moveLimit = newLimit;
    }

    public static int getMoveLimit() {
        return moveLimit;
    }

    //move active player one grid index in N/S/E/W designation per int in move limit
        //If movesMadeThisTurn <= 0 no more moves this turn

    public static void main(String[] args) throws IOException {
        gold = new Treasure(6, 7, Integer.MAX_VALUE);
        boolean found = false;
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        do {
            System.out.println("Enter the square to search: (1 - 9 + 1 - 9)");
            String coordinates = reader.readLine();
            System.out.println("Enter 0 for N/S or 1 for E/W");
            String direction = reader.readLine();
            int returnVal = treasureSearch(Integer.parseInt(coordinates), Integer.parseInt(direction), 0);

            switch(returnVal) {
                case -2 -> {
                    System.out.println("Treasure Found!");
                    found = true;
                }
                case -1 -> {
                    System.out.println("Center!");
                }
                case 0 -> {
                    System.out.println("South OR East");
                    System.out.println(coordinates + " entered.");
                    if (Integer.parseInt(direction) == 0) {
                        System.out.println("South?");
                    } else {
                        System.out.println("West?");
                    }
                }
                case 1 -> {
                    System.out.println("North OR West");
                    System.out.println(coordinates + " entered.");
                    if (Integer.parseInt(direction) == 0) {
                        System.out.println("North?");
                    } else {
                        System.out.println("East?");
                    }
                }
            }
        } while (!found);

        System.out.println("End Program!");
    }

    public static int treasureSearch(int index, int direction, int treasureType) {
        //index = index searched
        //direction = search direction 0(N-S) / 1(E-W)
        //treasure = treasure type 0(gold) / 1(silver)

        Treasure selectedTreasure = (treasureType == 0 ? gold : silver);

        switch (direction) {
        case 0 -> { //N-S
                    //For N/S divide numb`er by 10 (int) and compare to X val
                    //if entered num / 10 (int) < X val return South
                    //return 0 == South
                    //else if > X val return North
                    //return 1 == North
                    //else return Center
                    //return -1 == Center`

                if (index == (gold.getPosX() * 10) + gold.getPosY()) {
                    return - 2;
                }
                int parsedInputX = index / 10;

                if (parsedInputX < selectedTreasure.getPosX()) {
                    return 0; //South
                } else if (parsedInputX > selectedTreasure.getPosX()) {
                    return 1; //North
                } else {
                    return -1; //center
                }
            }

            case 1 -> { // E-W
                        //take input and copy value to new variable
                        //reassign temp to temp divided by (temp div by 10 (int)))
                        //multiply temp by 10
                        //subtract num entered from temp
                        //if subtraction val > Y return East
                        //return 0 == East
                        //else if subtraction val < Y return West
                        //return 1 == West
                        //else return center
                        //return -1 == Center

                int parsedInputY = index % 10;

                if (parsedInputY > selectedTreasure.getPosY()) {
                    return 0; //East
                } else if (parsedInputY < selectedTreasure.getPosY()) {
                    return 1; //West
                } else {
                    return -1; //Center
                }
            }
        }
        return -1;
    }

    public void diveEventLoop(int verifyX, int verifyY, int diveIndex) {
        //dive state (timer active, if timer <= 0 abort dive immediately)
        int timer = 12;

        if (validateDiveLocation(verifyX, verifyY)) {
            int sectorAddress = (verifyX * 10) + verifyY;

            do {
                timer -= board.getDepth(sectorAddress, diveIndex);;
                //check for treasure
                //prompt user for up or next diveIndex
            } while (timer < 0);
        }
    }

    //fill air to max (timer)
    //generate depth values for each of the 9 indexes
    //prompt player for dive location
    //validate input 1 - 9
    //start timer
    //lock into dive state for length == difference between current depth and destination depth
    //check for treasure
    //check odds of treasure occurring in space
    //if odds are 1 get treasure and exit
    //else roll probability based on chests remaining and indexes unexplored
    //if chest, deduct from chests remaining and add to dive chest count
    //else advance
    //if air <= 0
    //drop chests, return to surface
    //else continue
    //prompt player with dive grid again, with current index number replaced with up
    //if another index is selected, repeat above logic
    //else lock into dive state for length of difference of current depth and destination depth (-1)
    //exit diveEventLoop

    private boolean validateDiveLocation(int x, int y) {
        if ((gold.getPosX() == x || silver.getPosX() == x) && (gold.getPosY() == y || silver.getPosY() == y)) {
            return true;
        }

        return false;
    }


}
