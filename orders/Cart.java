package orders;

import products.Product;
import java.util.*;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void add(Product p, int qty) {
        items.add(new CartItem(p, qty));
    }

    public List<CartItem> getItems() { return items; }

    public double getTotal() {
        double sum = 0;
        for (CartItem ci : items) sum += ci.getSubtotal();
        return sum;
    }

    public boolean isEmpty() { return items.isEmpty(); }

    public void clear() { items.clear(); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (CartItem ci : items) {
            sb.append(ci.getProduct().getName())
              .append(" x ").append(ci.getQuantity())
              .append(" = ").append(ci.getSubtotal()).append("\n");
        }
        sb.append("Total: ").append(getTotal());
        return sb.toString();
    }
}