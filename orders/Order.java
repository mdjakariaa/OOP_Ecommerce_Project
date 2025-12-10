package orders;

import users.Customer;
import orders.CartItem;
import java.util.*;
import products.Product;

public class Order {
    private static int COUNTER = 1000;
    private final String orderId;
    private final Customer customer;
    private final List<CartItem> items;
    private final double total;

    public Order(Customer customer, List<CartItem> items) {
        this.orderId = "ORD" + (++COUNTER);
        this.customer = customer;
        this.items = new ArrayList<>(items);
        double sum = 0;
        for (CartItem ci : items) sum += ci.getSubtotal();
        this.total = sum;
    }

    public String getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<CartItem> getItems() { return items; }
    public double getTotal() { return total; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(orderId).append(" - ").append(customer.getName())
          .append(" | Total: ").append(total).append("\n");
        for (CartItem ci : items) {
            sb.append("  • ").append(ci.getProduct().getName())
              .append(" x ").append(ci.getQuantity())
              .append(" = ").append(ci.getSubtotal()).append("\n");
        }
        return sb.toString();
    }
}