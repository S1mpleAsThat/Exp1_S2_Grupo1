package Tiendaderopa;


import Tiendaderopa.decorator.Component;
import Tiendaderopa.decorator.ProductoBase;
import Tiendaderopa.decorator.Descuento10Decorator;
import Tiendaderopa.decorator.DescuentoCategoriaDecorator;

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

   
    public void applyDiscount(Product product, double percentage) {
        double discountAmount = product.getPrice() * (percentage / 100.0);
        double finalPrice = product.getPrice() - discountAmount;
        product.setPrice(finalPrice);
    }

    
    public double aplicarDecoradores(Product product, Component componenteDecorado) {
        double finalPrice = componenteDecorado.getPrecio();
        product.setPrice(finalPrice);
        return finalPrice;
    }


    public Component construirCadena(Product product, boolean aplicar10, String categoriaObjetivo, double porcentajeCategoria) {
        Component comp = new ProductoBase(product);
        if (aplicar10) {
            comp = new Descuento10Decorator(comp);
        }
        if (categoriaObjetivo != null && !categoriaObjetivo.isBlank()) {
            comp = new DescuentoCategoriaDecorator(comp, categoriaObjetivo, porcentajeCategoria);
        }
        return comp;
    }
}