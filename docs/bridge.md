# 🌉 Patrón Bridge

> **Categoría:** Estructural (GoF) · **También llamado:** Puente (Handle / Body)

![Infografía Bridge](infografia_patron.png)

## 1. Definición
El patrón **Bridge** (puente) **desacopla una abstracción de su implementación** para que las dos puedan **variar de forma independiente**. La abstracción mantiene una **referencia** a la interfaz de implementación (el «puente») y **delega** en ella por **composición**, en lugar de heredar de una implementación concreta.

## 2. Caso de uso: Avisar a los aventureros del gremio
El gremio necesita avisos **básicos** (informativos) y **urgentes** (en mayúsculas, con plazo y recordatorio), y debe enviarlos por **consola** y por **correo**. Si cada combinación fuera una subclase (`BasicaPorConsola`, `UrgentePorCorreo`…), cada tipo o canal nuevo multiplicaría las clases y repetiría código.

Las notificaciones (`NotificacionBasica`, `NotificacionUrgente`) deciden **qué** se comunica: asunto, tono y número de envíos. Los canales (`CanalConsola`, `CanalCorreo`, `CanalPergamino`) deciden **cómo** sale: una línea en consola, un correo simulado en la bandeja de salida o un pergamino en el tablón. Se unen con `new NotificacionUrgente(new CanalCorreo(...))`.

## 3. Participantes
| Rol del patrón | Clase | Responsabilidad |
|---|---|---|
| **Abstracción** | `Notificacion` | Guarda `protected final CanalDeSalida canal` y define `enviar(...)` |
| **Abstracción refinada** | `NotificacionBasica` | Un aviso informativo; delega en `canal.entregar(...)` |
| **Abstracción refinada** | `NotificacionUrgente` | Aviso en mayúsculas con plazo + recordatorio; delega dos veces |
| **Implementador** | `CanalDeSalida` | Interfaz de bajo nivel: `entregar(destinatario, asunto, cuerpo)` |
| **Implementador concreto** | `CanalConsola` | Escribe una línea en la consola |
| **Implementador concreto** | `CanalCorreo` | Arma un correo simulado y lo guarda en la bandeja de salida |
| Implementador concreto (agregado después) | `CanalPergamino` | Clava el aviso en el tablón; prueba la extensibilidad |
| Cliente | `DemostracionPuente` | Combina tipos y canales y ejecuta el caso de uso |

## 4. Código clave
**La abstracción guarda la referencia a la implementación (el puente) y delega:**
```java
public abstract class Notificacion {
    protected final CanalDeSalida canal;            // composición: el puente

    protected Notificacion(CanalDeSalida canal) { this.canal = canal; }

    public abstract List<String> enviar(String destinatario, String mensaje);
}
```

**Una abstracción refinada decide QUÉ se envía; el canal decide CÓMO:**
```java
public List<String> enviar(String destinatario, String mensaje) {      // NotificacionUrgente
    String aviso = canal.entregar(destinatario, "¡URGENTE!", mensaje.toUpperCase() + " (responde antes de 1 hora)");
    String recordatorio = canal.entregar(destinatario, "Recordatorio urgente", "Sigue pendiente: " + mensaje);
    return List.of(aviso, recordatorio);
}
```

**El cliente combina en ejecución, sin una clase por pareja:**
```java
new NotificacionBasica(new CanalConsola());
new NotificacionBasica(new CanalCorreo("gremio.reino"));
new NotificacionUrgente(new CanalConsola());
new NotificacionUrgente(new CanalCorreo("gremio.reino"));
```

## 5. Roles de abstracción e implementación y el costo de la separación
#### Rol de la abstracción

La **abstracción** es lo que usa el cliente: `Notificacion` y sus
**abstracciones refinadas** `NotificacionBasica` y `NotificacionUrgente`.
Responde a la pregunta **«¿qué se comunica?»**: el asunto, el tono (mayúsculas y
plazo en la urgente) y cuántos envíos se hacen (la urgente manda aviso +
recordatorio). **No sabe** por dónde sale el mensaje: solo conoce la interfaz
`CanalDeSalida`, que recibe en el constructor y guarda en el campo
`protected final CanalDeSalida canal`.

#### Rol de la implementación

La **implementación** es la interfaz `CanalDeSalida` (el **implementador**) y
sus clases concretas `CanalConsola`, `CanalCorreo` y `CanalPergamino`.
Responde a **«¿cómo sale el mensaje?»** con una operación de bajo nivel,
`entregar(destinatario, asunto, cuerpo)`, que no sabe nada de avisos básicos
o urgentes.

#### El puente: composición y delegación

```text
Notificacion ──(canal: CanalDeSalida)──► CanalDeSalida
   ▲ básica, urgente                        ▲ consola, correo, pergamino
```

Las dos jerarquías crecen **por separado**: un tipo nuevo (por ejemplo,
«recordatorio diario») es **una** clase y funciona con todos los canales; un
canal nuevo (`CanalPergamino`) es **una** clase y funciona con todos los tipos,
como muestran los pasos 5 y 6 de la demostración.

| | Sin Bridge (herencia por pareja) | Con Bridge |
|---|---|---|
| 2 tipos × 2 canales | 4 subclases | 2 + 2 = 4 clases concretas |
| 2 tipos × 3 canales | 6 subclases | 2 + 3 = 5 clases concretas |
| 4 tipos × 5 canales | 20 subclases | 4 + 5 = 9 clases concretas |
| Cambiar de canal | crear otra subclase | `new Tipo(otroCanal)` |

#### El costo de añadir esta separación en un sistema simple

Bridge no es gratis. Si el gremio solo tuviera **un tipo de aviso y un canal**,
bastaría **una clase** con un método `enviar`. Con el patrón harían falta
**cuatro piezas** (`Notificacion`, `NotificacionBasica`, `CanalDeSalida` y
`CanalConsola`), y además:

- **Más indirección:** cada aviso pasa por una llamada extra
  (notificación → canal); al depurar hay que saltar entre dos jerarquías.
- **Diseño anticipado:** hay que acertar con la interfaz `CanalDeSalida`
  antes de tener varias implementaciones; si se queda corta (por ejemplo, el
  correo necesita adjuntos), cambiarla afecta a **todos** los canales.
- **Más archivos y conceptos** para un equipo que tal vez nunca agregue un
  segundo canal (principio YAGNI).

Por eso Bridge conviene cuando **las dos dimensiones realmente varían** (aquí:
2 tipos y 3 canales, con más en camino). En un sistema simple y estable es
mejor empezar con una clase y refactorizar hacia Bridge cuando aparezca la
segunda dimensión.

## 6. Cuándo usarlo
- Una clase tiene **dos dimensiones** que crecen por separado (tipo de aviso y canal, forma y color, control y dispositivo).
- Quieres **cambiar o elegir la implementación en tiempo de ejecución**.
- La herencia produciría una **explosión de subclases** por combinación.
- Quieres ocultar al cliente los detalles de la implementación (por ejemplo, de una plataforma).

## 7. Ventajas y limitaciones
| 👍 Ventajas | 👎 Limitaciones |
|---|---|
| Sin una clase por cada combinación (suma en lugar de producto) | Más clases e interfaces que una solución directa |
| Abstracción e implementación evolucionan por separado | Exagerado si solo hay un tipo o un canal |
| Las combinaciones se eligen en tiempo de ejecución | Una llamada indirecta más por operación |
| Principio abierto/cerrado: nuevos tipos o canales sin tocar los existentes | La interfaz del implementador debe diseñarse bien desde el principio |

## 8. Patrones relacionados
- **Adapter:** se aplica *después* para hacer compatibles clases existentes; Bridge se diseña *antes* para que varíen por separado.
- **Strategy:** también usa composición, pero cambia un algoritmo; Bridge separa dos jerarquías completas.
- **Abstract Factory:** puede crear la pareja abstracción + implementación adecuada.

## 9. Diagramas
![Diagrama de clases](uml/diagrama-clases.svg)

![Diagrama de secuencia](uml/diagrama-secuencia.svg)
