import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Order {
    private final Client client;
    private final List<Item> items;
    private final double discountRate;

    public Order(Client client, double discountRate) {
        if (client == null) {
            throw new IllegalArgumentException("Cliente é obrigatório.");
        }
        if (discountRate < 0 || discountRate > 1) {
            throw new IllegalArgumentException("Taxa de desconto inválida.");
        }

        this.client = client;
        this.discountRate = discountRate;
        this.items = new ArrayList<>();
    }

    public void addItem(String productName, int quantity, double unitPrice) {
        items.add(new Item(productName, quantity, unitPrice));
    }

    public Client getClient() {
        return client;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public double calculateSubtotal() {
        double total = 0;
        for (Item item : items) {
            total += item.calculateSubtotal();
        }
        return total;
    }

    public double calculateDiscount() {
        return DiscountPolicy.calculateDiscount(calculateSubtotal(), discountRate);
    }

    public double calculateFinalTotal() {
        return calculateSubtotal() - calculateDiscount();
    }

    public void sendConfirmationEmail() {
        String message = buildConfirmationMessage();
        EmailService.sendEmail(client.getEmail(), message);
    }

    private String buildConfirmationMessage() {
        return "Pedido recebido! Obrigado pela compra.";
    }
}