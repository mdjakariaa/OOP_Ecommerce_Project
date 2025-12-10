package orders;

public class Invoice {
    public static String build(Order order) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== INVOICE =====\n");
        sb.append("Order: ").append(order.getOrderId()).append("\n");
        sb.append("Customer: ").append(order.getCustomer().getName()).append("\n");
        sb.append("-------------------\n");
        for (CartItem ci : order.getItems()) {
            sb.append(ci.getProduct().getName())
              .append(" x ").append(ci.getQuantity())
              .append(" = ").append(ci.getSubtotal()).append("\n");
        }
        sb.append("-------------------\n");
        sb.append("TOTAL: ").append(order.getTotal()).append("\n");
        return sb.toString();
    }
}