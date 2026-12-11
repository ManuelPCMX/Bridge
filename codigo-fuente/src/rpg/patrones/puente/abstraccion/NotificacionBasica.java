package rpg.patrones.puente.abstraccion;

import rpg.patrones.puente.implementacion.CanalDeSalida;

import java.util.List;

/**
 * <b>Rol en el patrón: Abstracción refinada.</b>
 *
 * <p>Aviso informativo: un solo envío con asunto neutro. Funciona con
 * cualquier {@link CanalDeSalida}.</p>
 */
public final class NotificacionBasica extends Notificacion {

    /**
     * Crea una notificación básica conectada a un canal.
     *
     * @param canal implementación en la que se delega
     */
    public NotificacionBasica(CanalDeSalida canal) {
        super(canal);
    }

    /**
     * Envía un único aviso informativo.
     *
     * @param destinatario aventurero que recibe el aviso
     * @param mensaje      contenido del aviso
     * @return una entrega
     */
    @Override
    public List<String> enviar(String destinatario, String mensaje) {
        validar(destinatario, mensaje);
        return List.of(canal.entregar(destinatario, "Aviso del gremio", mensaje));
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerTipo() {
        return "básica";
    }
}
