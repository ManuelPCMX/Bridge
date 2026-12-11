package rpg.patrones.puente.implementacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <b>Rol en el patrón: Implementador concreto</b> agregado después.
 *
 * <p>Clava el aviso como pergamino en el tablón del gremio. Existe para
 * demostrar que se puede añadir una implementación nueva sin crear ni tocar
 * ninguna clase de notificación.</p>
 */
public final class CanalPergamino implements CanalDeSalida {

    /** Pergaminos clavados en el tablón. */
    private final List<String> tablon = new ArrayList<>();

    /** {@inheritDoc} */
    @Override
    public String obtenerNombre() {
        return "pergamino";
    }

    /**
     * Escribe el aviso en un pergamino y lo clava en el tablón.
     *
     * @param destinatario aventurero al que va dirigido
     * @param asunto       título del pergamino
     * @param cuerpo       texto del pergamino
     * @return el pergamino escrito
     */
    @Override
    public String entregar(String destinatario, String asunto, String cuerpo) {
        String pergamino = "[PERGAMINO en el tablón] «" + asunto + "» para " + destinatario + ": " + cuerpo;
        tablon.add(pergamino);
        return pergamino;
    }

    /** {@inheritDoc} */
    @Override
    public int contarEntregas() {
        return tablon.size();
    }

    /**
     * Pergaminos clavados.
     *
     * @return lista de solo lectura del tablón
     */
    public List<String> obtenerTablon() {
        return Collections.unmodifiableList(tablon);
    }
}
