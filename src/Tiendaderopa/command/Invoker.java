package Tiendaderopa.command;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Cristobal
 */
public class Invoker {
    private final List<Command> comandos = new ArrayList<>();

    public void agregarComando(Command comando) {
        comandos.add(comando);
    }

    public void ejecutarComandos() {
        for (Command c : comandos) {
            c.ejecutar();
        }
        comandos.clear();
    }
}