package Models;

import java.util.Arrays;
import java.util.HashMap;

public class Game {
    private RNGenerator rnGenerator;
    private Board board;
    private Player[] players;
    private Player activePlayer;
    private Treasure gold;
    private Treasure silver;
    private int goal;
    private int dice;

    public Game(Board board, int goal) {
        rnGenerator = new RNGenerator();
        this.board = board;
        this.goal = goal;
    }

    private void generatePlayers() {
        players = new Player[4];

        //todo: prompts
        //prompt num players: manage setup player objs
        int numPlayers = 4;
        int roll = rnGenerator.rollSix(2);

        int[] highRoll = {0, roll};
        HashMap<Integer, Integer> rollMap = new HashMap<>();

        roll = rnGenerator.rollEight(1);
        rollMap.put(roll, 1);

        players[0] = new Player(0, roll);

        for (int i = 1; i < numPlayers; i++) {
            //create player objects
            do {
                roll = rnGenerator.rollEight(1);
            } while (rollMap.containsKey(roll));

            players[i] = new Player(i, roll);
            rollMap.put(roll, 1);

            //gen initiative
            roll = rnGenerator.rollSix(2);

            if (roll > highRoll[1]) {
                highRoll = new int[] {i, roll};
            }

        }
        activePlayer = players[highRoll[0]];
    }

    private void generateTreasures() {
        int[] treasureLocations = new int[4];

        for (int i = 0 ; i < 4; i++) {
            treasureLocations[i] = (rnGenerator.rollEight(1));
        }

        //X, X, Y, Y
        Treasure a = new Treasure(treasureLocations[0], treasureLocations[2], (rnGenerator.rollSix(1) + (rnGenerator.rollTwo(1) == 1 ? 2 : 1 )));
        Treasure b = new Treasure(treasureLocations[1], treasureLocations[3], (rnGenerator.rollSix(1) + (rnGenerator.rollTwo(1) == 1 ? 2 : 1 )));

        gold = rnGenerator.rollTwo(1) == 1 ? a :  b;
        if (gold == a) {
            silver = b;
        } else {
            silver = a;
        }
    }

    public void setup(int val) {

        //Generate Player Characters, Boats, Starting Locations
        generatePlayers();

        //Generate Treasure Locations:
        generateTreasures();

        //Debug Output if setup entered with arg 1
        if (val == 1) {
            outputSetupDebug();
        }

        //enter game loop
    }

    private void outputSetupDebug() {
        System.out.println("-------------------\nGame Info\n\nPlayer Info");

        for (int i = 0; i < players.length; i++) {
            String arrayString = Arrays.toString(players[i].getBoat().getPosition());

            System.out.printf("%s Boat: ", players[i].getBoat().getColor());

            switch (arrayString) {
                case "[2, 7, 2]" -> System.out.println("Pirate Landing");
                case "[1, 2, 6]" -> System.out.println("Recovery Point");
                case "[2, 8, 4]" -> System.out.println("Fortune's Point");
                case "[2, 2, 2]" -> System.out.println("Diver's Landing");
                case "[7, 7, 4]" -> System.out.println("Atlantis");
                case "[7, 1, 3]" -> System.out.println("Stirling Point");
                case "[8, 6, 3]" -> System.out.println("Prosperity");
                case "[7, 2, 7]" -> System.out.println("Ingotsport");
            }
        }

        System.out.printf("\nActive (first) Player: %s Boat\n\n", activePlayer.getBoat().getColor());

        System.out.println("Treasure Info");

        System.out.println("Gold: " + gold.getPosX() + "" + gold.getPosY() + ": Chest Count:" + gold.getChestCount() + "\nSilver: " + silver.getPosX() + "" + silver.getPosY() + ": Chest Count: " + silver.getChestCount());

        System.out.println("-------------------");
    }

}












