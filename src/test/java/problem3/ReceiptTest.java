package problem3;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ReceiptTest {

    @Test
    void empty_receipt_total_is_zero() {
        assertEquals(new BigDecimal("0.00"), new Receipt().getTotal());
    }

    @Test
    void total_is_price_times_units_of_every_line() throws IsClosedException {
        Receipt receipt = new Receipt();
        receipt.addLine(new BigDecimal("2.50"), 4);
        assertEquals(new BigDecimal("10.00"), receipt.getTotal());
        receipt.addLine(new BigDecimal("0.35"), 3);
        assertEquals(new BigDecimal("11.05"), receipt.getTotal());
    }

    @Test
    void line_with_zero_units_adds_nothing() throws IsClosedException {
        Receipt receipt = new Receipt();
        receipt.addLine(new BigDecimal("7.00"), 0);
        assertEquals(new BigDecimal("0.00"), receipt.getTotal());
    }

    @Test
    void taxes_are_added_to_the_total() throws IsClosedException {
        Receipt receipt = new Receipt();
        receipt.addLine(new BigDecimal("10.00"), 2);
        receipt.addTaxes(new BigDecimal("21"));
        assertEquals(new BigDecimal("24.20"), receipt.getTotal());
    }

    @Test
    void total_with_taxes_is_rounded_to_cents() throws IsClosedException {
        Receipt receipt = new Receipt();
        receipt.addLine(new BigDecimal("0.99"), 1);
        receipt.addTaxes(new BigDecimal("21"));
        assertEquals(new BigDecimal("1.20"), receipt.getTotal());
    }

    @Test
    void closed_receipt_rejects_lines_and_keeps_its_total() throws IsClosedException {
        Receipt receipt = new Receipt();
        receipt.addLine(new BigDecimal("10.00"), 1);
        receipt.addTaxes(new BigDecimal("21"));
        assertThrows(IsClosedException.class, () -> receipt.addLine(new BigDecimal("5.00"), 1));
        assertEquals(new BigDecimal("12.10"), receipt.getTotal());
    }

    @Test
    void taxes_cannot_be_added_twice() throws IsClosedException {
        Receipt receipt = new Receipt();
        receipt.addTaxes(new BigDecimal("21"));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("10")));
    }
}
