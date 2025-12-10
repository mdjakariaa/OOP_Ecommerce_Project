package products;

public class Clothes extends Product {
    private String size;

    public Clothes(String id, String name, double price, int stock, String size) {
        super(id, name, price, stock);
        this.size = size;
    }

    public String getSize() { return size; }

    @Override
    public String getCategory() { return "Clothes"; }
}