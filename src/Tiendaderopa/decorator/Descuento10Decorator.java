package Tiendaderopa.decorator;

/**
 *
 * @author Cristobal
 */
public class Descuento10Decorator extends Decorator {

    public Descuento10Decorator(Component componente) {
        super(componente);
    }

    @Override
    public double getPrecio() {
        return componente.getPrecio() * 0.90;
    }
}