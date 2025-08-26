package Tiendaderopa.decorator;

import Tiendaderopa.Product;

/**
 *
 * @author Cristobal
 */
public class ProductoBase implements Component {
    private final Product product;

    public ProductoBase(Product product) {
        this.product = product;
    }

    @Override
    public String getNombre() {
        return product.getName();
    }

    @Override
    public String getCategoria() {
        return product.getCategory();
    }

    @Override
    public double getPrecio() {
        return product.getPrice();
    }
}