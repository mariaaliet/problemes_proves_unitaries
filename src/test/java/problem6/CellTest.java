package problem6;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CellTest {

    private FakeRandom random;
    private Cell cell;

    @BeforeEach
    void setUp() {
        random = new FakeRandom();
        cell = new Cell(random);
    }

    // posa un arbre a la cel·la buida i torna a deixar l'atzar sense efecte
    private void plantTree() {
        random.number = 0.0;
        cell.step(false);
        random.number = 0.99;
    }

    @Test
    void new_cell_is_empty() {
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void empty_cell_stays_empty_without_luck() {
        cell.step(false);
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void empty_cell_does_not_catch_fire() {
        cell.step(true);
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void tree_grows_with_luck() {
        plantTree();
        assertEquals(State.TREE, cell.getState());
    }

    @Test
    void tree_stays_without_fire_or_luck() {
        plantTree();
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
    }

    @Test
    void tree_catches_fire_from_a_neighbour() {
        plantTree();
        cell.step(true);
        assertEquals(State.BURNING, cell.getState());
    }

    @Test
    void tree_catches_fire_by_itself() {
        plantTree();
        random.number = 0.0;
        cell.step(false);
        assertEquals(State.BURNING, cell.getState());
    }

    @Test
    void burning_cell_becomes_empty_whatever_happens() {
        plantTree();
        cell.step(true);
        random.number = 0.0;
        cell.step(true);
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void full_cycle_when_everything_happens() {
        random.number = 0.0;
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
        cell.step(false);
        assertEquals(State.BURNING, cell.getState());
        cell.step(false);
        assertEquals(State.EMPTY, cell.getState());
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
    }
}
