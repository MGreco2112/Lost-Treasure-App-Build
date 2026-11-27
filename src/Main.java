import Models.Board;
import Models.Game;

public class Main {

    public static void main(String[] args) {
        Game testGame = new Game(new Board(TestMap.createNewMap(0)), 0);
        testGame.setup(1);
    }
}