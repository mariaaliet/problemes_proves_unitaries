package problem8;

import java.math.BigDecimal;

public class ReceiptPrinterImpl implements ReceiptPrinter {

    private String output = "";

    @Override
    public void init() {
        output = output + "Acme S.A.\n";
    }

    @Override
    public void addProduct(String description, int quantity, BigDecimal price) {
        output = output + description + "\t" + quantity + "\t" + price + "\n";
    }

    @Override
    public void addTaxes(BigDecimal taxes) {
        output = output + "TAXES\t" + taxes + "\n";
    }

    @Override
    public void print(BigDecimal total) {
        output = output + "----------\n";
        output = output + "TOTAL\t" + total + "\n";
    }

    @Override
    public String getOutput() {
        return output;
    }
}
