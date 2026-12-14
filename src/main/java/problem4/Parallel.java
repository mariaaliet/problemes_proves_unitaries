package problem4;

public class Parallel extends Composed implements Task {

    @Override
    public int durationInDays() {
        int longest = 0;
        for (Task subtask : getSubtasks()) {
            if (subtask.durationInDays() > longest) {
                longest = subtask.durationInDays();
            }
        }
        return longest;
    }
}
