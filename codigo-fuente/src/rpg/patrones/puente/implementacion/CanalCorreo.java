package rpg.patrones.puente.implementacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <b>Rol en el patrón: Implementador concreto.</b>
 *
 * <p>Simula el envío por correo electrónico: arma el mensaje con dirección,
 * asunto y cuerpo, y lo deja en una bandeja de salida en memoria (no usa
 * red real ni credenciales).</p>
 */
public final class CanalCorreo implements CanalDeSalida {

    /** Dominio de las direcciones de correo del gremio. */
    private final String dominio;

    /** Bandeja de salida simulada. */
    private final List<String> bandejaDeSalida = new ArrayList<>();

    /**
     * Crea el canal de correo para un dominio.
     *
     * @param dominio dominio de las direcciones, por ejemplo {@code gremio.reino}
     */
    public CanalCorreo(String dominio) {
        if (dominio == null || dominio.isBlank()) {
            throw new IllegalArgumentException("El canal de correo necesita un dominio.");
        }
        this.dominio = dominio;
    }

    /** {@inheritDoc} */
    @Override
    public String obtenerNombre() {
        return "correo";
    }

    /**
     * Arma el correo y lo deja en la bandeja de salida.
     *
     * @param destinatario aventurero que recibe el aviso (se convierte en dirección)
     * @param asunto       asunto del correo
     * @param cuerpo       cuerpo del correo
     * @return el correo armado
     */
    @Override
    public String entregar(String destinatario, String asunto, String cuerpo) {
        String correo = "[CORREO]  Para: " + destinatario + "@" + dominio + " | Asunto: " + asunto + " | " + cuerpo;
        bandejaDeSalida.add(correo);
        return correo;
    }

    /** {@inheritDoc} */
    @Override
    public int contarEntregas() {
        return bandejaDeSalida.size();
    }

    /**
     * Correos que se han «enviado».
     *
     * @return lista de solo lectura de la bandeja de salida
     */
    public List<String> obtenerBandejaDeSalida() {
        return Collections.unmodifiableList(bandejaDeSalida);
    }
}
