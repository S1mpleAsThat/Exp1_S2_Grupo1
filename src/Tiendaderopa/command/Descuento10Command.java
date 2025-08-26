
package Tiendaderopa.command;

import Tiendaderopa.DiscountManager;
import Tiendaderopa.Product;
import Tiendaderopa.decorator.Component;
import Tiendaderopa.decorator.ProductoBase;
import Tiendaderopa.decorator.Descuento10Decorator;

/**
 *
 * @author Cristobal
 */
public class Descuento10Command implements Command {
    private final DiscountManager manager;
    private final Product product;

    public Descuento10Command(DiscountManager manager, Product product) {
        this.manager = manager;
        this.product = product;
    }

    @Override
    public void ejecutar() {
        Component base = new ProductoBase(product);
        Component decorado = new Descuento10Decorator(base);
        manager.aplicarDecoradores(product, decorado);
    }

    @Override
    public String descripcion() {
        return "Aplicar 10% a " + product.getName();
    }
}