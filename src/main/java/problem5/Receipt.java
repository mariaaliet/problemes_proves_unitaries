package problem5;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Receipt {

    private final ProductsDB productsDB;
    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed = false;

    // la base de dades es passa al constructor, i als tests s'hi passa un doble
    public Receipt(ProductsDB productsDB) {
        this.productsDB = productsDB;
    }

    public void addLine(String productID, int numUnits)
            throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        BigDecimal pricePerUnit = productsDB.getPrice(productID);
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
