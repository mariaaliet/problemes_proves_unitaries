package problem4;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ParallelTest {

    @Test
    void without_subtasks_everything_is_zero() {
        Parallel task = new Parallel();
        assertEquals(BigDecimal.ZERO, task.costInEuros());
        assertEquals(0, task.durationInDays());
    }

    @Test
    void cost_is_the_sum_of_the_subtasks() {
        Parallel task = new Parallel();
        task.addSubtask(new FakeTask("100.00", 2));
        task.addSubtask(new FakeTask("50.50", 5));
        assertEquals(new BigDecimal("150.50"), task.costInEuros());
    }

    @Test
    void duration_is_the_longest_subtask() {
        Parallel task = new Parallel();
        task.addSubtask(new FakeTask("1", 2));
        task.addSubtask(new FakeTask("1", 5));
        task.addSubtask(new FakeTask("1", 1));
        assertEquals(5, task.durationInDays());
    }

    @Test
    void longest_subtask_first() {
        Parallel task = new Parallel();
        task.addSubtask(new FakeTask("1", 9));
        task.addSubtask(new FakeTask("1", 3));
        assertEquals(9, task.durationInDays());
    }

    @Test
    void real_tasks_nested_inside() {
        Sequential backend = new Sequential();
        backend.addSubtask(new Simple(new BigDecimal("800.00"), 2));
        backend.addSubtask(new Simple(new BigDecimal("1200.00"), 4));
        Parallel task = new Parallel();
        task.addSubtask(backend);
        task.addSubtask(new Simple(new BigDecimal("1000.00"), 5));
        assertEquals(new BigDecimal("3000.00"), task.costInEuros());
        assertEquals(6, task.durationInDays());
    }
}
