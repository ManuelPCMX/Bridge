package rpg;

import rpg.patrones.puente.DemostracionPuente;

/**
 * Punto de entrada del proyecto <b>"Reino de Patrones - Bridge"</b>.
 *
 * <p>Ejecuta paso a paso el caso de uso del patrón <b>Bridge</b>:
 * <i>Avisar a los aventureros del gremio</i>.</p>
 *
 * <p>Uso: {@code java rpg.Principal}</p>
 */
public final class Principal {

    /** Clase de arranque: no se instancia. */
    private Principal() {
    }

    /**
     * Método principal: ejecuta la demostración del patrón.
     *
     * @param argumentos no se usan
     */
    public static void main(String[] argumentos) {
        DemostracionPuente.ejecutar();

        System.out.println();
        System.out.println("Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!");
    }
}
