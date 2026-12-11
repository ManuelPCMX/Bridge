package rpg.patrones.puente.abstraccion;

import rpg.patrones.puente.implementacion.CanalDeSalida;

import java.util.List;

/**
 * <b>Rol en el patrón: Abstracción</b> (lado de la abstracción del puente).
 *
 * <p>Una notificación decide <i>qué</i> se comunica (asunto, tono, cuántas
 * veces). <i>Cómo</i> sale el mensaje lo decide el {@link CanalDeSalida} que
 * recibe por <b>composición</b> en el constructor: la notificación guarda la
 * referencia y <b>delega</b> en ella. Así, tipos de notificación y canales
 * varían por separado.</p>
 */
public abstract class Notificacion {

    /** El puente: referencia a la implementación (composición). */
    protected final CanalDeSalida canal;

    /**
     * Construye la notificación con el canal que usará.
     *
     * @param canal implementación en la que se delega la entrega
     * @throws IllegalArgumentException si el canal es {@code null}
     */
    protected Notificacion(CanalDeSalida canal) {
        if (canal == null) {
            throw new IllegalArgumentException("La notificación necesita un canal de salida.");
        }
        this.canal = canal;
    }

    /**
     * Envía la notificación delegando la entrega en el canal.
     *
     * @param destinatario aventurero que recibe el aviso
     * @param mensaje      contenido del aviso
     * @return lo que el canal entregó (una línea por entrega)
     */
    public abstract List<String> enviar(String destinatario, String mensaje);

    /**
     * Nombre del tipo de notificación.
     *
     * @return por ejemplo «básica» o «urgente»
     */
    public abstract String obtenerTipo();

    /**
     * Canal al que está conectada la notificación.
     *
     * @return la implementación del puente
     */
    public CanalDeSalida obtenerCanal() {
        return canal;
    }

    /**
     * Valida los datos comunes a todas las notificaciones.
     *
     * @param destinatario destinatario recibido
     * @param mensaje      mensaje recibido
     */
    protected static void validar(String destinatario, String mensaje) {
        if (destinatario == null || destinatario.isBlank() || mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("La notificación necesita destinatario y mensaje.");
        }
    }
}
