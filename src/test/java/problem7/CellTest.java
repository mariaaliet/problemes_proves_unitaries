package problem7;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CellTest {

    // els dies que tarda a recuperar-se, el RECOVERP de Cell
    private static final int RECOVERY_DAYS = 5;

    private FakeRandom random;
    private Cell cell;

    @BeforeEach
    void setUp() {
        random = new FakeRandom();
        cell = new Cell(random);
    }

    @Test
    void new_cell_is_susceptible() {
        assertEquals(State.SUSCEPTIBLE, cell.getState());
    }

    @Test
    void stays_susceptible_without_infected_neighbours_or_luck() {
        for (int day = 0; day < 10; day++) {
            cell.step(false);
            assertEquals(State.SUSCEPTIBLE, cell.getState());
        }
    }

    @Test
    void infected_by_a_neighbour() {
        cell.step(true);
        assertEquals(State.INFECTED, cell.getState());
    }

    @Test
    void infected_by_itself() {
        random.number = 0.0;
        cell.step(false);
        assertEquals(State.INFECTED, cell.getState());
    }

    @Test
    void infected_every_day_until_it_recovers() {
        cell.step(true);
        for (int day = 1; day < RECOVERY_DAYS; day++) {
            cell.step(false);
            assertEquals(State.INFECTED, cell.getState(), "dia " + day);
        }
        cell.step(false);
        assertEquals(State.RECOVERED, cell.getState());
    }

    @Test
    void infected_neighbours_do_not_slow_down_recovery() {
        cell.step(true);
        for (int day = 0; day < RECOVERY_DAYS; day++) {
            cell.step(true);
        }
        assertEquals(State.RECOVERED, cell.getState());
    }

    @Test
    void recovered_is_never_infected_again() {
        cell.step(true);
        for (int day = 0; day < RECOVERY_DAYS; day++) {
            cell.step(false);
        }
        random.number = 0.0;
        for (int day = 0; day < 10; day++) {
            cell.step(true);
            assertEquals(State.RECOVERED, cell.getState());
        }
    }
}
