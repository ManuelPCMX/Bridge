package rpg.patrones.puente.abstraccion;

import rpg.patrones.puente.implementacion.CanalDeSalida;

import java.util.List;
import java.util.Locale;

/**
 * <b>Rol en el patrón: Abstracción refinada.</b>
 *
 * <p>Aviso urgente: asunto marcado, mensaje en mayúsculas con plazo de
 * respuesta y un recordatorio adicional. Funciona con cualquier
 * {@link CanalDeSalida} sin saber cuál es.</p>
 */
public final class NotificacionUrgente extends Notificacion {

    /**
     * Crea una notificación urgente conectada a un canal.
     *
     * @param canal implementación en la que se delega
     */
    public NotificacionUrgente(CanalDeSalida canal) {
        super(canal);
    }

    /**
     * Envía el aviso urgente y un recordatorio por el mismo canal.
     *
     * @param destinatario aventurero que recibe el aviso
     * @param mensaje      contenido del aviso
     * @return dos entregas: aviso y recordatorio
     */
    @Override
    public List<String> enviar(String destinatario, String mensaje) {
        validar(destinatario, mensaje);
        String aviso = canal.entregar(destinatario, "¡URGENTE!",
                mensaje.toUpperCase(Locale.ROOT) + " (responde antes de 1 hora)");
        String recordatorio = canal.entregar(destinatario, "Recordatorio urgente", "Sigue pendiente: " + mensaje);
        return List.of(aviso, recordatorio);
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerTipo() {
        return "urgente";
    }
}
