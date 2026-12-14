package problem4;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class SequentialTest {

    @Test
    void without_subtasks_everything_is_zero() {
        Sequential task = new Sequential();
        assertEquals(BigDecimal.ZERO, task.costInEuros());
        assertEquals(0, task.durationInDays());
    }

    @Test
    void cost_is_the_sum_of_the_subtasks() {
        Sequential task = new Sequential();
        task.addSubtask(new FakeTask("100.00", 2));
        task.addSubtask(new FakeTask("50.50", 5));
        assertEquals(new BigDecimal("150.50"), task.costInEuros());
    }

    @Test
    void duration_is_the_sum_of_the_subtasks() {
        Sequential task = new Sequential();
        task.addSubtask(new FakeTask("1", 2));
        task.addSubtask(new FakeTask("1", 5));
        task.addSubtask(new FakeTask("1", 0));
        assertEquals(7, task.durationInDays());
    }
}
