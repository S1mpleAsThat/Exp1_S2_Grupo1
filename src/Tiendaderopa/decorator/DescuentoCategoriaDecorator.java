package Tiendaderopa.decorator;

/**
 *
 * @author Cristobal
 */
public class DescuentoCategoriaDecorator extends Decorator {
    private final String categoriaObjetivo;
    private final double porcentaje; // 20 = 20%

    public DescuentoCategoriaDecorator(Component componente, String categoriaObjetivo, double porcentaje) {
        super(componente);
        this.categoriaObjetivo = categoriaObjetivo;
        this.porcentaje = porcentaje;
    }

    @Override
    public double getPrecio() {
        if (getCategoria() != null && getCategoria().equalsIgnoreCase(categoriaObjetivo)) {
            return componente.getPrecio() * (1 - (porcentaje / 100.0));
        }
        return componente.getPrecio();
    }
}