package Tiendaderopa.command;

import Tiendaderopa.DiscountManager;
import Tiendaderopa.Product;
import Tiendaderopa.decorator.Component;
import Tiendaderopa.decorator.ProductoBase;
import Tiendaderopa.decorator.DescuentoCategoriaDecorator;

/**
 *
 * @author Cristobal
 */
public class DescuentoCategoriaCommand implements Command {
    private final DiscountManager manager;
    private final Product product;
    private final String categoriaObjetivo;
    private final double porcentaje;

    public DescuentoCategoriaCommand(DiscountManager manager, Product product, String categoriaObjetivo, double porcentaje) {
        this.manager = manager;
        this.product = product;
        this.categoriaObjetivo = categoriaObjetivo;
        this.porcentaje = porcentaje;
    }

    @Override
    public void ejecutar() {
        Component base = new ProductoBase(product);
        Component decorado = new DescuentoCategoriaDecorator(base, categoriaObjetivo, porcentaje);
        manager.aplicarDecoradores(product, decorado);
    }

    @Override
    public String descripcion() {
        return "Aplicar " + porcentaje + "% categoría '" + categoriaObjetivo + "' a " + product.getName();
    }
}
