package rpg.pruebas;

import rpg.patrones.puente.abstraccion.Notificacion;
import rpg.patrones.puente.abstraccion.NotificacionBasica;
import rpg.patrones.puente.abstraccion.NotificacionUrgente;
import rpg.patrones.puente.implementacion.CanalConsola;
import rpg.patrones.puente.implementacion.CanalCorreo;
import rpg.patrones.puente.implementacion.CanalDeSalida;
import rpg.patrones.puente.implementacion.CanalPergamino;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static rpg.pruebas.Verificador.esVerdadero;
import static rpg.pruebas.Verificador.lanzaExcepcion;
import static rpg.pruebas.Verificador.sonIguales;

/**
 * Pruebas del patrón <b>Bridge</b> ({@link Notificacion} y {@link CanalDeSalida}).
 */
public final class PruebasPuente {

    private PruebasPuente() {
    }

    /** Consola que escribe en memoria para no ensuciar la salida de las pruebas. */
    private static CanalConsola consolaEnMemoria(ByteArrayOutputStream memoria) {
        return new CanalConsola(new PrintStream(memoria, true, StandardCharsets.UTF_8));
    }

    /**
     * Ejecuta todas las pruebas del patrón.
     *
     * @param v verificador que acumula los resultados
     */
    public static void ejecutar(Verificador v) {
        v.grupo("Bridge - Notificacion y CanalDeSalida");

        v.prueba("la abstracción guarda una referencia final a la interfaz de implementación", () -> {
            Field campo = null;
            for (Field candidato : Notificacion.class.getDeclaredFields()) {
                if (candidato.getName().equals("canal")) {
                    campo = candidato;
                }
            }
            esVerdadero(campo != null, "Notificacion debería tener el campo canal");
            sonIguales(CanalDeSalida.class, campo.getType());
            esVerdadero(Modifier.isFinal(campo.getModifiers()), "el puente debería ser final");
            esVerdadero(Modifier.isAbstract(Notificacion.class.getModifiers()), "Notificacion es abstracta");
            esVerdadero(CanalDeSalida.class.isInterface(), "CanalDeSalida es una interfaz");
        });

        v.prueba("las abstracciones refinadas no conocen ningún canal concreto", () -> {
            for (Class<?> clase : List.of(Notificacion.class, NotificacionBasica.class, NotificacionUrgente.class)) {
                for (Field campo : clase.getDeclaredFields()) {
                    esVerdadero(!campo.getType().getSimpleName().startsWith("Canal") || campo.getType() == CanalDeSalida.class,
                            clase.getSimpleName() + " depende de un canal concreto");
                }
            }
        });

        v.prueba("básica + consola: una línea escrita en la consola", () -> {
            ByteArrayOutputStream memoria = new ByteArrayOutputStream();
            List<String> entregas = new NotificacionBasica(consolaEnMemoria(memoria)).enviar("aria", "Hola");
            sonIguales(1, entregas.size());
            sonIguales("[CONSOLA] aria | Aviso del gremio | Hola", entregas.get(0));
            esVerdadero(memoria.toString(StandardCharsets.UTF_8).contains("Aviso del gremio"), "debería escribirse en la consola");
        });

        v.prueba("básica + correo: un correo en la bandeja de salida", () -> {
            CanalCorreo correo = new CanalCorreo("gremio.reino");
            new NotificacionBasica(correo).enviar("borin", "Tu espada está lista");
            sonIguales(1, correo.obtenerBandejaDeSalida().size());
            esVerdadero(correo.obtenerBandejaDeSalida().get(0).contains("borin@gremio.reino"), "debería usar la dirección");
        });

        v.prueba("urgente + consola: aviso en mayúsculas y recordatorio", () -> {
            ByteArrayOutputStream memoria = new ByteArrayOutputStream();
            CanalConsola consola = consolaEnMemoria(memoria);
            List<String> entregas = new NotificacionUrgente(consola).enviar("aria", "Un dragón ataca");
            sonIguales(2, entregas.size());
            sonIguales(2, consola.contarEntregas());
            esVerdadero(entregas.get(0).contains("¡URGENTE!") && entregas.get(0).contains("UN DRAGÓN ATACA"), "aviso urgente");
            esVerdadero(entregas.get(1).contains("Recordatorio urgente"), "recordatorio");
        });

        v.prueba("urgente + correo: dos correos con asunto urgente", () -> {
            CanalCorreo correo = new CanalCorreo("gremio.reino");
            new NotificacionUrgente(correo).enviar("borin", "El puente se derrumba");
            sonIguales(2, correo.contarEntregas());
            esVerdadero(correo.obtenerBandejaDeSalida().get(0).contains("Asunto: ¡URGENTE!"), "asunto urgente");
        });

        v.prueba("un canal nuevo funciona con las notificaciones existentes", () -> {
            CanalPergamino pergamino = new CanalPergamino();
            new NotificacionUrgente(pergamino).enviar("cael", "Se busca curandero");
            new NotificacionBasica(pergamino).enviar("cael", "Mercado el sábado");
            sonIguales(3, pergamino.obtenerTablon().size());
        });

        v.prueba("la misma instancia de canal se comparte entre tipos de notificación", () -> {
            CanalCorreo correo = new CanalCorreo("gremio.reino");
            Notificacion basica = new NotificacionBasica(correo);
            Notificacion urgente = new NotificacionUrgente(correo);
            esVerdadero(basica.obtenerCanal() == urgente.obtenerCanal(), "deberían compartir el canal");
            basica.enviar("aria", "a");
            urgente.enviar("aria", "b");
            sonIguales(3, correo.contarEntregas());
        });

        v.prueba("no existe una clase por combinación: solo 2 abstracciones y 3 implementaciones", () -> {
            sonIguales(Notificacion.class, NotificacionBasica.class.getSuperclass());
            sonIguales(Notificacion.class, NotificacionUrgente.class.getSuperclass());
            for (Class<?> canal : List.of(CanalConsola.class, CanalCorreo.class, CanalPergamino.class)) {
                esVerdadero(CanalDeSalida.class.isAssignableFrom(canal), canal.getSimpleName() + " implementa CanalDeSalida");
                esVerdadero(Modifier.isFinal(canal.getModifiers()), canal.getSimpleName() + " es final");
            }
        });

        v.prueba("validaciones: canal nulo, destinatario o mensaje vacíos", () -> {
            lanzaExcepcion(IllegalArgumentException.class, () -> new NotificacionBasica(null));
            lanzaExcepcion(IllegalArgumentException.class, () -> new NotificacionUrgente(new CanalPergamino()).enviar("", "x"));
            lanzaExcepcion(IllegalArgumentException.class, () -> new NotificacionBasica(new CanalPergamino()).enviar("aria", " "));
            lanzaExcepcion(IllegalArgumentException.class, () -> new CanalCorreo(""));
        });
    }
}
