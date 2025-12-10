package products;

public class Electronics extends Product {
    private int warrantyMonths;

    public Electronics(String id, String name, double price, int stock, int warrantyMonths) {
        super(id, name, price, stock);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() { return warrantyMonths; }

    @Override
    public String getCategory() { return "Electronics"; }
}