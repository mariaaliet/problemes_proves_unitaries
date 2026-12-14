package problem7;

import java.util.Random;

public class Cell {

    private static double PINFECT = 0.00006;
    private static int RECOVERP = 5;

    private final Random random;
    private State state = State.SUSCEPTIBLE;
    // dies que li queden per recuperar-se mentre està infectat
    private int daysLeft = 0;

    public Cell() {
        this(new Random());
    }

    Cell(Random random) {
        this.random = random;
    }

    public State getState() {
        return state;
    }

    public void step(boolean hasInfectedNeighbour) {
        if (state == State.SUSCEPTIBLE) {
            if (hasInfectedNeighbour || random.nextDouble() < PINFECT) {
                state = State.INFECTED;
                daysLeft = RECOVERP;
            }
        } else if (state == State.INFECTED) {
            daysLeft = daysLeft - 1;
            if (daysLeft == 0) {
                state = State.RECOVERED;
            }
        }
        // un RECOVERED ja no canvia mai
    }
}
