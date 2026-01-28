class BillCalculator {

    private static final double TAX_RATE = 0.18; // 18% GST

    double calculateSubTotal(int quantity, double price) {

        if (quantity <= 0 || price <= 0) {
            return 0;
        }

        return quantity * price;
    }

    double calculateTax(double subTotal) {
        return subTotal * TAX_RATE;
    }

    double calculateGrandTotal(int quantity, double price) {

        double subTotal = calculateSubTotal(quantity, price);
        double tax = calculateTax(subTotal);

        return subTotal + tax;
    }
}
