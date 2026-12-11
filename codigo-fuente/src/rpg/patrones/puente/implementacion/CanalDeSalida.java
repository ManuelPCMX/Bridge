package rpg.patrones.puente.implementacion;

/**
 * <b>Rol en el patrón: Implementador</b> (lado de la implementación del puente).
 *
 * <p>Define la operación de bajo nivel que todas las vías de salida saben
 * hacer: entregar un texto a un destinatario. Las notificaciones (la
 * abstracción) no saben si el aviso sale por consola, por correo o por
 * pergamino: solo llaman a {@link #entregar(String, String, String)}.</p>
 */
public interface CanalDeSalida {

    /**
     * Nombre corto del canal, para mostrarlo en la demostración.
     *
     * @return nombre del canal
     */
    String obtenerNombre();

    /**
     * Entrega un mensaje ya preparado por la notificación.
     *
     * @param destinatario identificador del aventurero que recibe el aviso
     * @param asunto       asunto o título del aviso
     * @param cuerpo       texto del aviso
     * @return representación de lo que realmente se entregó
     */
    String entregar(String destinatario, String asunto, String cuerpo);

    /**
     * Número de entregas realizadas por este canal.
     *
     * @return cantidad de entregas
     */
    int contarEntregas();
}
