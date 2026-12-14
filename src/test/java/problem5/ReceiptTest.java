package problem5;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ReceiptTest {

    // doble de la base de dades: només coneix dos productes, i compta quantes vegades la consulten
    private static class FakeProductsDB implements ProductsDB {

        int timesAsked = 0;

        @Override
        public BigDecimal getPrice(String productID) throws DoesNotExistException {
            timesAsked++;
            if (productID.equals("BREAD")) {
                return new BigDecimal("1.50");
            }
            if (productID.equals("MILK")) {
                return new BigDecimal("0.95");
            }
            throw new DoesNotExistException("No existeix el producte " + productID);
        }
    }

    @Test
    void empty_receipt_total_is_zero() {
        Receipt receipt = new Receipt(new FakeProductsDB());
        assertEquals(new BigDecimal("0.00"), receipt.getTotal());
    }

    @Test
    void prices_come_from_the_db() throws Exception {
        Receipt receipt = new Receipt(new FakeProductsDB());
        receipt.addLine("BREAD", 2);
        receipt.addLine("MILK", 4);
        assertEquals(new BigDecimal("6.80"), receipt.getTotal());
    }

    @Test
    void db_is_asked_once_per_line() throws Exception {
        FakeProductsDB db = new FakeProductsDB();
        Receipt receipt = new Receipt(db);
        receipt.addLine("BREAD", 2);
        receipt.addLine("BREAD", 1);
        receipt.addLine("MILK", 1);
        assertEquals(3, db.timesAsked);
    }

    @Test
    void total_with_taxes() throws Exception {
        Receipt receipt = new Receipt(new FakeProductsDB());
        receipt.addLine("BREAD", 2);
        receipt.addLine("MILK", 4);
        receipt.addTaxes(new BigDecimal("10"));
        assertEquals(new BigDecimal("7.48"), receipt.getTotal());
    }

    @Test
    void unknown_product_throws_and_adds_nothing() throws Exception {
        Receipt receipt = new Receipt(new FakeProductsDB());
        receipt.addLine("BREAD", 1);
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("CHEESE", 1));
        assertEquals(new BigDecimal("1.50"), receipt.getTotal());
    }

    @Test
    void closed_receipt_throws_without_asking_the_db() throws Exception {
        FakeProductsDB db = new FakeProductsDB();
        Receipt receipt = new Receipt(db);
        receipt.addTaxes(new BigDecimal("10"));
        assertThrows(IsClosedException.class, () -> receipt.addLine("BREAD", 1));
        assertEquals(0, db.timesAsked);
    }

    @Test
    void taxes_cannot_be_added_twice() throws Exception {
        Receipt receipt = new Receipt(new FakeProductsDB());
        receipt.addTaxes(new BigDecimal("10"));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("10")));
    }
}
