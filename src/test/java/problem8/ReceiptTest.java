package problem8;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReceiptTest {

    // doble de la base de dades amb dos productes; un producte a null és que ja no hi és
    private static class FakeProductsDB implements ProductsDB {

        ProductDTO bread = product("BREAD", "Pa", "1.50");
        ProductDTO milk = product("MILK", "Llet", "0.95");

        @Override
        public ProductDTO getProduct(String productID) throws DoesNotExistException {
            if (productID.equals("BREAD") && bread != null) {
                return bread;
            }
            if (productID.equals("MILK") && milk != null) {
                return milk;
            }
            throw new DoesNotExistException("No existeix el producte " + productID);
        }
    }

    // doble de la impressora: apunta cada crida que rep, en ordre
    private static class SpyPrinter implements ReceiptPrinter {

        List<String> calls = new ArrayList<>();

        @Override
        public void init() {
            calls.add("init");
        }

        @Override
        public void addProduct(String description, int quantity, BigDecimal price) {
            calls.add("addProduct " + description + " " + quantity + " " + price);
        }

        @Override
        public void addTaxes(BigDecimal taxes) {
            calls.add("addTaxes " + taxes);
        }

        @Override
        public void print(BigDecimal total) {
            calls.add("print " + total);
        }

        @Override
        public String getOutput() {
            return String.join("\n", calls);
        }
    }

    private static ProductDTO product(String productID, String description, String price) {
        ProductDTO product = new ProductDTO();
        product.setProductID(productID);
        product.setDescription(description);
        product.setPrice(new BigDecimal(price));
        return product;
    }

    private FakeProductsDB db;
    private SpyPrinter printer;
    private Receipt receipt;

    @BeforeEach
    void setUp() {
        db = new FakeProductsDB();
        printer = new SpyPrinter();
        receipt = new Receipt(db, printer);
    }

    @Test
    void open_receipt_cannot_be_printed() throws Exception {
        receipt.addLine("BREAD", 2);
        assertThrows(IsNotClosedException.class, () -> receipt.printReceipt());
        assertTrue(printer.calls.isEmpty());
    }

    @Test
    void empty_receipt_prints_header_taxes_and_total() throws Exception {
        receipt.addTaxes(new BigDecimal("10"));
        receipt.printReceipt();
        assertEquals(Arrays.asList("init", "addTaxes 0.00", "print 0.00"), printer.calls);
    }

    @Test
    void prints_every_product_in_order() throws Exception {
        receipt.addLine("BREAD", 2);
        receipt.addLine("MILK", 4);
        receipt.addTaxes(new BigDecimal("10"));
        receipt.printReceipt();
        assertEquals(Arrays.asList(
                "init",
                "addProduct Pa 2 1.50",
                "addProduct Llet 4 0.95",
                "addTaxes 0.68",
                "print 7.48"), printer.calls);
    }

    @Test
    void missing_product_prints_nothing() throws Exception {
        receipt.addLine("BREAD", 2);
        receipt.addLine("MILK", 1);
        receipt.addTaxes(new BigDecimal("10"));
        db.milk = null;
        assertThrows(DoesNotExistException.class, () -> receipt.printReceipt());
        assertTrue(printer.calls.isEmpty());
    }

    @Test
    void price_is_the_one_from_when_the_line_was_added() throws Exception {
        receipt.addLine("BREAD", 2);
        db.bread = product("BREAD", "Pa", "9.99");
        receipt.addTaxes(new BigDecimal("0"));
        receipt.printReceipt();
        assertEquals(Arrays.asList("init", "addProduct Pa 2 1.50", "addTaxes 0.00", "print 3.00"), printer.calls);
    }

    @Test
    void description_is_read_when_printing() throws Exception {
        receipt.addLine("BREAD", 1);
        db.bread = product("BREAD", "Pa de pagès", "1.50");
        receipt.addTaxes(new BigDecimal("0"));
        receipt.printReceipt();
        assertEquals("addProduct Pa de pagès 1 1.50", printer.calls.get(1));
    }

    @Test
    void unknown_product_cannot_be_added() {
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("CHEESE", 1));
    }

    @Test
    void closed_receipt_does_not_accept_lines() throws Exception {
        receipt.addTaxes(new BigDecimal("10"));
        assertThrows(IsClosedException.class, () -> receipt.addLine("BREAD", 1));
    }
}
