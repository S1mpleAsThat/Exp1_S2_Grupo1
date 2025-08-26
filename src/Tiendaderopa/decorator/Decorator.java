package Tiendaderopa.decorator;

/**
 *
 * @author Cristobal
 */
public abstract class Decorator implements Component {
    protected final Component componente;

    public Decorator(Component componente) {
        this.componente = componente;
    }

    @Override
    public String getNombre() {
        return componente.getNombre();
    }

    @Override
    public String getCategoria() {
        return componente.getCategoria();
    }

    @Override
    public double getPrecio() {
        return componente.getPrecio();
    }
}