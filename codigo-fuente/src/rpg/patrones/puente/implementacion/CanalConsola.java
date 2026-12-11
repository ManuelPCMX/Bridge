package rpg.patrones.puente.implementacion;

import java.io.PrintStream;

/**
 * <b>Rol en el patrón: Implementador concreto.</b>
 *
 * <p>Escribe el aviso en una consola (por defecto la salida estándar). Es la
 * vía más simple: una sola línea con destinatario, asunto y cuerpo.</p>
 */
public final class CanalConsola implements CanalDeSalida {

    /** Flujo donde se escribe (la consola real o uno de prueba). */
    private final PrintStream salida;

    /** Entregas realizadas. */
    private int entregas;

    /** Crea un canal que escribe en la salida estándar. */
    public CanalConsola() {
        this(System.out);
    }

    /**
     * Crea un canal que escribe en el flujo indicado.
     *
     * @param salida flujo de destino (útil para las pruebas)
     */
    public CanalConsola(PrintStream salida) {
        if (salida == null) {
            throw new IllegalArgumentException("El canal de consola necesita un flujo de salida.");
        }
        this.salida = salida;
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerNombre() {
        return "consola";
    }

    /**
     * Escribe el aviso en una línea de la consola.
     *
     * @param destinatario aventurero que recibe el aviso
     * @param asunto       asunto del aviso
     * @param cuerpo       texto del aviso
     * @return la línea escrita
     */
    @Override
    public String entregar(String destinatario, String asunto, String cuerpo) {
        String linea = "[CONSOLA] " + destinatario + " | " + asunto + " | " + cuerpo;
        salida.println("         " + linea);
        entregas++;
        return linea;
    }

    /** {@inheritDoc} */
    @Override
    public int contarEntregas() {
        return entregas;
    }
}
