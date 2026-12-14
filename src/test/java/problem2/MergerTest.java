package problem2;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

public class MergerTest {

    private final Merger merger = new Merger();

    @Test
    void two_empty_lists() {
        assertEquals(Collections.emptyList(), merger.mergeSorted(Collections.emptyList(), Collections.emptyList()));
    }

    @Test
    void one_empty_list_gives_the_other() {
        assertEquals(Arrays.asList(4, 8), merger.mergeSorted(Collections.emptyList(), Arrays.asList(4, 8)));
        assertEquals(Arrays.asList(4, 8), merger.mergeSorted(Arrays.asList(4, 8), Collections.emptyList()));
    }

    @Test
    void second_list_before_the_first() {
        assertEquals(Arrays.asList(1, 2, 5, 6), merger.mergeSorted(Arrays.asList(5, 6), Arrays.asList(1, 2)));
    }

    @Test
    void mixed_lists() {
        assertEquals(Arrays.asList(1, 2, 3, 4, 7, 8, 9),
                merger.mergeSorted(Arrays.asList(1, 4, 7), Arrays.asList(2, 3, 8, 9)));
    }

    @Test
    void numbers_in_both_lists_appear_once() {
        assertEquals(Arrays.asList(1, 3, 5, 6), merger.mergeSorted(Arrays.asList(1, 3, 5), Arrays.asList(3, 5, 6)));
    }

    @Test
    void negative_numbers_and_zero() {
        assertEquals(Arrays.asList(-5, -3, 0, 5), merger.mergeSorted(Arrays.asList(-5, 0, 5), Arrays.asList(-3, 0)));
    }

    @Test
    void unsorted_list_is_rejected() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(1, 2), Arrays.asList(9, 4)));
    }

    @Test
    void list_with_repeats_is_rejected() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(7, 7), Arrays.asList(1, 2)));
    }

    @Test
    void input_lists_are_not_changed() {
        List<Integer> list1 = Arrays.asList(1, 3);
        List<Integer> list2 = Arrays.asList(2, 3);
        merger.mergeSorted(list1, list2);
        assertEquals(Arrays.asList(1, 3), list1);
        assertEquals(Arrays.asList(2, 3), list2);
    }
}
