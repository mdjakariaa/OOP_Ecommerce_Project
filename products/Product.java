package products;

public abstract class Product {
    private final String id;
    private final String name;
    protected double price;
    protected int stock;

    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock(int qty) { this.stock -= qty; }
    public void increaseStock(int qty) { this.stock += qty; }

    public abstract String getCategory();

    @Override
    public String toString() {
        return "[" + getCategory() + "] " + id + " - " + name + " | Price: " + price + " | Stock: " + stock;
    }
}