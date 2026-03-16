class InvoicePrinter {
    public static void print(Order order) {
        printClient(order);
        printItems(order);
        printTotals(order);
    }

    private static void printClient(Order order) {
        System.out.println("Cliente: " + order.getClient().getName());
    }

    private static void printItems(Order order) {
        for (Item item : order.getItems()) {
            System.out.println(
                    item.getQuantity() + "x " +
                            item.getProductName() +
                            " - R$" + item.getUnitPrice()
            );
        }
    }

    private static void printTotals(Order order) {
        System.out.println("Subtotal: R$" + order.calculateSubtotal());
        System.out.println("Desconto: R$" + order.calculateDiscount());
        System.out.println("Total final: R$" + order.calculateFinalTotal());
    }
}