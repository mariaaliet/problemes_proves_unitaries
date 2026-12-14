package problem4;

import java.math.BigDecimal;

// doble de Task: retorna el cost i la durada que se li donen
public class FakeTask implements Task {

    private final BigDecimal cost;
    private final int days;

    public FakeTask(String cost, int days) {
        this.cost = new BigDecimal(cost);
        this.days = days;
    }

    @Override
    public BigDecimal costInEuros() {
        return cost;
    }

    @Override
    public int durationInDays() {
        return days;
    }
}
