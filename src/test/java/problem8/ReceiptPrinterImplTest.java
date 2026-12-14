package problem8;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ReceiptPrinterImplTest {

    @Test
    void nothing_printed_gives_empty_output() {
        assertEquals("", new ReceiptPrinterImpl().getOutput());
    }

    @Test
    void full_receipt_format() {
        ReceiptPrinter printer = new ReceiptPrinterImpl();
        printer.init();
        printer.addProduct("Pa", 2, new BigDecimal("1.50"));
        printer.addProduct("Llet", 4, new BigDecimal("0.95"));
        printer.addTaxes(new BigDecimal("0.68"));
        printer.print(new BigDecimal("7.48"));
        String expected = "Acme S.A.\n"
                + "Pa\t2\t1.50\n"
                + "Llet\t4\t0.95\n"
                + "TAXES\t0.68\n"
                + "----------\n"
                + "TOTAL\t7.48\n";
        assertEquals(expected, printer.getOutput());
    }
}
