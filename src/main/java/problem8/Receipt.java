package problem8;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Receipt {

    private final ProductsDB productsDB;
    private final ReceiptPrinter printer;

    // una posició per línia del rebut, a les tres llistes
    private final List<String> productIDs = new ArrayList<>();
    private final List<Integer> units = new ArrayList<>();
    private final List<BigDecimal> prices = new ArrayList<>();

    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed = false;

    public Receipt(ProductsDB productsDB, ReceiptPrinter printer) {
        this.productsDB = productsDB;
        this.printer = printer;
    }

    public void addLine(String productID, int numUnits)
            throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        // el preu es guarda ara: si després canvia a la base de dades, el rebut no varia
        BigDecimal price = productsDB.getProduct(productID).getPrice();
        productIDs.add(productID);
        units.add(numUnits);
        prices.add(price);
        subtotal = subtotal.add(price.multiply(new BigDecimal(numUnits)));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("El rebut ja està tancat");
        }
        // s'arrodoneix a cèntims perquè les línies impreses sumin el total
        taxes = subtotal.multiply(percent).divide(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP);
        closed = true;
    }

    public BigDecimal getTotal() {
        return subtotal.add(taxes).setScale(2, RoundingMode.HALF_UP);
    }

    public void printReceipt() throws DoesNotExistException, IsNotClosedException {
        if (!closed) {
            throw new IsNotClosedException("Només es pot imprimir un rebut tancat");
        }
        // primer es busquen totes les descripcions: si en falta una, no s'imprimeix res
        List<String> descriptions = new ArrayList<>();
        for (String productID : productIDs) {
            descriptions.add(productsDB.getProduct(productID).getDescription());
        }
        printer.init();
        for (int i = 0; i < productIDs.size(); i++) {
            printer.addProduct(descriptions.get(i), units.get(i), prices.get(i));
        }
        printer.addTaxes(taxes);
        printer.print(getTotal());
    }
}
