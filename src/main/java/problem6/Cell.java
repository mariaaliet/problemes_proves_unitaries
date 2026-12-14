package problem6;

import java.util.Random;

public class Cell {

    private static double PBURN = 0.00006;
    private static double PGROWTH = 0.01;

    private final Random random;
    private State state = State.EMPTY;

    public Cell() {
        this(new Random());
    }

    // als tests s'hi passa una subclasse de Random que retorna el número que vol el test
    Cell(Random random) {
        this.random = random;
    }

    public State getState() {
        return state;
    }

    public void step(boolean hasBurningNeighbour) {
        if (state == State.BURNING) {
            state = State.EMPTY;
        } else if (state == State.TREE) {
            if (hasBurningNeighbour || random.nextDouble() < PBURN) {
                state = State.BURNING;
            }
        } else if (random.nextDouble() < PGROWTH) {
            state = State.TREE;
        }
    }
}
