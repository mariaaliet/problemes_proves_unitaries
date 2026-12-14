package problem3;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Receipt {

    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed = false;

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        subtotal = subtotal.add(pricePerUnit.multiply(new BigDecimal(numUnits)));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        taxes = subtotal.multiply(percent).divide(new BigDecimal(100));
        closed = true;
    }

    public BigDecimal getTotal() {
        return subtotal.add(taxes).setScale(2, RoundingMode.HALF_UP);
    }
}
