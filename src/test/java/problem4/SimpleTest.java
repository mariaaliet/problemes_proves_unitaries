package problem4;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class SimpleTest {

    @Test
    void cost_and_duration_are_the_ones_given() {
        Simple task = new Simple(new BigDecimal("150.00"), 3);
        assertEquals(new BigDecimal("150.00"), task.costInEuros());
        assertEquals(3, task.durationInDays());
    }

    @Test
    void free_task_of_zero_days() {
        Simple task = new Simple(BigDecimal.ZERO, 0);
        assertEquals(BigDecimal.ZERO, task.costInEuros());
        assertEquals(0, task.durationInDays());
    }
}
