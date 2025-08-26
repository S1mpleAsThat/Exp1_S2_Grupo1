package Tiendaderopa;

/**
 *
 * @author Cristobal
 */
public class Product {
    private String name;
    private double price;
    private String category;

    public Product(String name, double price) {
        this(name, price, "General");
    }

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}