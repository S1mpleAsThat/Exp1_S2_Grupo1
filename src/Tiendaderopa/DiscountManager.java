package Tiendaderopa;

/**
 *
 * @author Cristobal
 */
public class DiscountManager {
    private static DiscountManager instance;

    // Constructor privado para evitar instancias externas
    private DiscountManager() { }

    // Método estático para obtener la única instancia
    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    /**
     * Aplica un descuento (%) al producto
     * @param product producto al cual se le aplicará descuento
     * @param percentage porcentaje de descuento (ej: 10 = 10%)
     */
    public void applyDiscount(Product product, double percentage) {
        double discountAmount = product.getPrice() * (percentage / 100.0);
        double finalPrice = product.getPrice() - discountAmount;
        product.setPrice(finalPrice);
    }
}