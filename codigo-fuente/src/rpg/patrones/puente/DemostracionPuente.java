package rpg.patrones.puente;

import rpg.patrones.puente.abstraccion.Notificacion;
import rpg.patrones.puente.abstraccion.NotificacionBasica;
import rpg.patrones.puente.abstraccion.NotificacionUrgente;
import rpg.patrones.puente.implementacion.CanalConsola;
import rpg.patrones.puente.implementacion.CanalCorreo;
import rpg.patrones.puente.implementacion.CanalDeSalida;
import rpg.patrones.puente.implementacion.CanalPergamino;
import rpg.utilidades.Consola;

import java.util.List;

/**
 * Demostración paso a paso del caso de uso <b>Avisar a los aventureros del
 * gremio</b> con el patrón <b>Bridge</b>.
 *
 * <p>Combina dos tipos de notificación (abstracción) con dos canales
 * (implementación) en cuatro parejas independientes, sin una clase por
 * pareja; luego agrega un tercer canal sin tocar las notificaciones y muestra
 * el costo de la separación.</p>
 */
public final class DemostracionPuente {

    /** Clase de utilidad: no se instancia. */
    private DemostracionPuente() {
    }

    /**
     * Ejecuta la demostración completa.
     */
    public static void ejecutar() {
        Consola.titulo("Patrón Bridge  -  Avisar a los aventureros del gremio");

        // 1) Las dos jerarquías se crean por separado.
        Consola.subtitulo("Dos jerarquías independientes unidas por composición");
        CanalDeSalida consola = new CanalConsola();
        CanalDeSalida correo = new CanalCorreo("gremio.reino");
        Consola.info("Abstracción: Notificacion -> NotificacionBasica, NotificacionUrgente");
        Consola.info("Implementación: CanalDeSalida -> CanalConsola, CanalCorreo");
        Consola.info("Cada notificación recibe su canal en el constructor y delega en él.");

        // 2) Cuatro combinaciones, ninguna con clase propia.
        Consola.subtitulo("Cuatro combinaciones sin una clase por pareja");
        List<Notificacion> combinaciones = List.of(
                new NotificacionBasica(consola),
                new NotificacionBasica(correo),
                new NotificacionUrgente(consola),
                new NotificacionUrgente(correo));
        String[] mensajes = {
            "La misión del bosque empieza al amanecer",
            "Tu espada está lista en la forja",
            "Un dragón ataca la aldea del norte",
            "El puente del río se derrumba"
        };
        String[] destinatarios = {"aria", "borin", "aria", "borin"};
        for (int i = 0; i < combinaciones.size(); i++) {
            Notificacion notificacion = combinaciones.get(i);
            String construccion = "new " + notificacion.getClass().getSimpleName() + "(new "
                    + notificacion.obtenerCanal().getClass().getSimpleName() + "(...))";
            Consola.paso(i + 1, String.format("%-48s -> notificación %s por %s", construccion,
                    notificacion.obtenerTipo(), notificacion.obtenerCanal().obtenerNombre()));
            List<String> entregas = notificacion.enviar(destinatarios[i], mensajes[i]);
            if (!(notificacion.obtenerCanal() instanceof CanalConsola)) {
                entregas.forEach(entrega -> System.out.println("         " + entrega));
            }
        }
        Consola.info("Entregas por consola: " + consola.contarEntregas() + " · entregas por correo: "
                + correo.contarEntregas() + " (la urgente envía aviso + recordatorio).");

        // 3) Agregar un canal nuevo no exige clases nuevas de notificación.
        Consola.subtitulo("Agregar un canal nuevo sin tocar las notificaciones");
        CanalPergamino pergamino = new CanalPergamino();
        Notificacion urgentePorPergamino = new NotificacionUrgente(pergamino);
        Consola.paso(5, "new NotificacionUrgente(new CanalPergamino())     -> notificación urgente por pergamino");
        urgentePorPergamino.enviar("cael", "Se busca curandero para la expedición")
                .forEach(entrega -> System.out.println("         " + entrega));
        Consola.paso(6, "new NotificacionBasica(new CanalPergamino())      -> notificación básica por pergamino");
        new NotificacionBasica(pergamino).enviar("cael", "El mercado abre el sábado")
                .forEach(entrega -> System.out.println("         " + entrega));

        // 4) Cuántas clases hacen falta.
        Consola.subtitulo("Clases necesarias: suma frente a producto");
        int tipos = 2;
        int canales = 3;
        Consola.info("Sin Bridge (una subclase por pareja): " + tipos + " x " + canales + " = " + tipos * canales
                + " clases (NotificacionUrgentePorCorreo, NotificacionBasicaPorConsola...).");
        Consola.info("Con Bridge: " + tipos + " + " + canales + " = " + (tipos + canales)
                + " clases concretas (+ 2 tipos base) y cualquier combinación en ejecución.");

        // 5) El costo en un sistema simple.
        Consola.subtitulo("El costo de la separación en un sistema simple");
        Consola.info("Con 1 tipo y 1 canal bastaría 1 clase; con Bridge hacen falta 4 piezas:");
        Consola.info("Notificacion + NotificacionBasica + CanalDeSalida + CanalConsola.");
        Consola.info("Cada aviso pasa por una llamada indirecta más (notificación -> canal).");
    }
}
