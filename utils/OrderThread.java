package utils;

import orders.Order;

public class OrderThread extends Thread {
    private final Order order;

    public OrderThread(Order order) {
        this.order = order;
    }

    @Override
    public void run() {
        try {
            System.out.println("Processing " + order.getOrderId() + " ...");
            Thread.sleep(1000);
            System.out.println("Completed " + order.getOrderId());
        } catch (InterruptedException e) {
            System.out.println("Order interrupted: " + order.getOrderId());
        }
    }
}