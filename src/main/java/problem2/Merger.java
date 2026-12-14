package problem2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Merger {

    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2)
            throws IllegalArgumentException {
        checkIncreasing(list1);
        checkIncreasing(list2);

        // s'ajunten les dues llistes, s'ordena tot i es treuen els repetits
        List<Integer> all = new ArrayList<>(list1);
        all.addAll(list2);
        Collections.sort(all);

        List<Integer> result = new ArrayList<>();
        for (Integer number : all) {
            // amb la llista ordenada, un repetit sempre queda just darrere de l'altre
            if (result.isEmpty() || !result.get(result.size() - 1).equals(number)) {
                result.add(number);
            }
        }
        return result;
    }

    private void checkIncreasing(List<Integer> list) {
        Integer previous = null;
        for (Integer number : list) {
            if (previous != null && number <= previous) {
                throw new IllegalArgumentException("La llista ha de ser creixent i sense repetits");
            }
            previous = number;
        }
    }
}
