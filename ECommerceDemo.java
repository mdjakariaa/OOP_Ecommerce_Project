import users.*;
import products.*;
import orders.*;
import payments.*;
import exceptions.*;
import utils.*;

import java.util.*;    // Map, LinkedHashMap, Scanner, List, etc.

public class ECommerceDemo {

    // ===== Fields =====
    private static Map<String, Product> catalog = new LinkedHashMap<>();
    //new LinkedHashMap<>() → Creates a LinkedHashMap, which keeps items in the order we insert them.

    private static Logger<String> logger = new Logger<>();
    // That means this logger will keep log messages as Strings (like "ORDER ORD1001 by HJN amount 31500.0").

    private static Customer demoCustomer = new Customer("C001", "HJN", "hjn@example.com");
    // Creates one demo customer object that the system will use for orders.

    // static block, It runs once, automatically, when the class is loaded into memory (before main() runs).
    static {
        //catalog.put(key, value) → adds a new entry to the map.
        catalog.put("E100", new Electronics("E100", "Smartphone", 15000, 10, 12));

        catalog.put("E101", new Electronics("E101", "Laptop", 65000, 5, 24));

        catalog.put("C200", new Clothes("C200", "T-Shirt", 500, 30, "L"));

        catalog.put("B300", new Book("B300", "Clean Code", 2500, 8, "Robert C. Martin"));

    }

    
    public static void main(String[] args) throws Exception {
        //throws Exception lets us avoid wrapping every checked exception at top-level.

        Scanner sc = new Scanner(System.in);
        // Reads user input

        Cart cart = new Cart();
        //A shopping cart object to collect CartItem(s) (product + quantity).

        boolean running = true;
        //Loop-control flag. While true, we keep showing the menu.

        System.out.println("=== Welcome to Console E-Commerce ===");

        while (running) {     // ===== Main menu loop =====
            System.out.println("\n1. Show Catalog");
            System.out.println("2. Add to Cart");
            System.out.println("3. Show Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Show Logs");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            // Read the user’s menu choice as an integer.

            try {
                switch (ch) {

                    case 1:
                        // ---- Show Catalog ----
                        for (Product p : catalog.values()) System.out.println(p);
                        // iterate over all Product values in the map.
                        break;

                    case 2:
                        // ---- Add to Cart ----
                        System.out.print("Enter Product ID: ");
                        String pid = sc.next();
                        Product p = catalog.get(pid);
                        if (p == null) {
                            System.out.println("Invalid product");
                            break;                       // invalid ID → back to menu
                        }

                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();          // how many units to add
                        if (qty <= 0) {
                            System.out.println("Invalid qty");
                            break;                       // reject non-positive amounts
                        }

                        if (qty > p.getStock())
                            throw new OutOfStockException("Only " + p.getStock() + " available!");
                        //cannot add more than available stock.

                        cart.add(p, qty);                // add item to the cart
                        System.out.println("Added to cart.");
                        break;

                    case 3:
                        // ---- Show Cart ----
                        if (cart.isEmpty()) System.out.println("Cart is empty.");
                        else System.out.println(cart);   // Cart.toString() prints items and total
                        break;

                    case 4:
                        // ---- Checkout ----
                        if (cart.isEmpty()) {
                            System.out.println("Cart is empty.");
                            break;
                        }

                        Order order = new Order(demoCustomer, cart.getItems());

                        // Reduce stock for each product which is being purchased
                        for (CartItem ci : cart.getItems()) {
                            ci.getProduct().reduceStock(ci.getQuantity());
                        }

                        System.out.println("Select Payment: 1) Cash  2) Card  3) Wallet");
                        int pch = sc.nextInt();          // choose payment method

                        Payable pay = null;
                        switch (pch) {
                            case 1:
                                pay = new CashPayment();
                                break;
                            case 2:         // if the card is valid than we are able to pay
                                System.out.print("Card number: ");
                                pay = new CardPayment(sc.next());
                                break;
                            case 3:         // if wallet balance more than the order's than we able to pay
                                System.out.print("Wallet balance: ");
                                pay = new WalletPayment(sc.nextDouble());
                                break;
                            default:
                                System.out.println("Invalid payment");
                                break;
                        }

                        if (pay == null) {
                            System.out.println("Payment failed. Try again.");
                            break;                       // return to menu if invalid choice
                        }

                        pay.pay(order.getTotal());

                        OrderThread ot = new OrderThread(order);
                        //A simple thread to simulate background order processing.

                        ot.start();  // begin processing
                        ot.join();   // wait until the order thread finishes

                        String invoice = Invoice.build(order);
                        System.out.println(invoice);
                        //Generate and print a simple receipt for the order.

                        logger.add("ORDER " + order.getOrderId()
                                + " by " + demoCustomer.getName()
                                + " amount " + order.getTotal());
                        //Record a log line for auditing.

                        cart.clear(); //empty the cart after successful checkout
                        break;

                    case 5:
                        // ---- Show Logs ----
                        logger.showAll();
                        //Prints all recorded log lines.
                        break;

                    case 6:
                        // ---- Exit ----
                        running = false;                 // leave the while loop
                        System.out.println("Exiting...");

                        ResourceCleaner r1 = new ResourceCleaner("TempCart");
                        r1 = null;
                        System.gc();
                        Thread.sleep(300);
                        //ResourceCleaner.finalize() prints a message if GC collects it.
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (OutOfStockException | InvalidPaymentException e) {
                //checked exceptions
                System.err.println("Error: " + e.getMessage());
            } catch (Exception e) {
                //anything unexpected that might occur inside the switch
                System.err.println("Something went wrong: " + e.getMessage());
            }
        }
    }
}
