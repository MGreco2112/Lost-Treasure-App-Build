package Models;

import java.util.Random;

public class RNGenerator {
    private Random random;

    public RNGenerator() {
        random = new Random();
    }

    public int rollTwo(int qty) {
        return (random.nextInt(2) + 1) * qty;
    }

    public int rollSix(int qty) {
        return (random.nextInt(6) + 1) * qty;
    }

    public int rollEight(int qty) {
        return (random.nextInt(8) + 1) * qty;
    }



}
