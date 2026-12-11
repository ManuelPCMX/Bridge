# 🌉 Patrón Bridge · Reino de Patrones

### Puente (Handle / Body) — Avisar a los aventureros del gremio

> Proyecto de **Ingeniería de Software** que implementa en Java el patrón
> **Bridge** mediante un caso de uso de **«Reino de Patrones»**, un videojuego
> de rol (RPG) original. El gremio avisa a sus aventureros con **notificaciones básicas y urgentes** (la **abstracción**) que salen por **consola, correo o pergamino** (la **implementación**). Cada notificación **guarda un `CanalDeSalida` por composición y delega** en él la entrega, así que las **4 combinaciones** pedidas (y las 6 posibles) se arman en ejecución **sin una clase por pareja**. El proyecto incluye un **flujo agéntico**
> de 5 agentes de IA y la validación humana del equipo.

☕ Java 17+ (probado con OpenJDK 26) · 🧪 10 pruebas, 0 fallidas · 📐 2 diagramas UML (SVG) · 🖼️ 1 infografía · 🤖 5 agentes · 🇪🇸 100 % en español

![Infografía del patrón Bridge](docs/infografia_patron.png)

---

## 📑 Contenido
1. [Problema y caso de uso](#-problema-y-caso-de-uso)
2. [Patrón aplicado](#-patrón-aplicado)
3. [Roles de abstracción e implementación y el costo de la separación](#-roles-de-abstracción-e-implementación-y-el-costo-de-la-separación)
4. [Estructura de carpetas](#-estructura-de-carpetas)
5. [Requisitos](#-requisitos)
6. [Instrucciones para ejecutar](#-instrucciones-para-ejecutar)
7. [Diagramas UML](#-diagramas-uml)
8. [Pruebas](#-pruebas)
9. [Flujo agéntico](#-flujo-agéntico)
10. [Documentación](#-documentación)
11. [Cumplimiento de la tarea](#-cumplimiento-de-la-tarea)
12. [Tecnologías y referencias](#-tecnologías-y-referencias)

---

## 🎮 Problema y caso de uso

| | |
|---|---|
| **Enunciado** | En un sistema de notificaciones, combinar tipos de notificación (básica y urgente) con canales de salida (correo y consola) usando Bridge para separar la abstracción de la implementación, de modo que ambas varíen sin crear una clase por cada combinación. |
| **Problema** | El gremio necesita avisos **básicos** (informativos) y **urgentes** (en mayúsculas, con plazo y recordatorio), y debe enviarlos por **consola** y por **correo**. Si cada combinación fuera una subclase (`BasicaPorConsola`, `UrgentePorCorreo`…), cada tipo o canal nuevo multiplicaría las clases y repetiría código. |
| **Caso de uso** | **Avisar a los aventureros del gremio.** Las notificaciones (`NotificacionBasica`, `NotificacionUrgente`) deciden **qué** se comunica: asunto, tono y número de envíos. Los canales (`CanalConsola`, `CanalCorreo`, `CanalPergamino`) deciden **cómo** sale: una línea en consola, un correo simulado en la bandeja de salida o un pergamino en el tablón. Se unen con `new NotificacionUrgente(new CanalCorreo(...))`. |
| **Actor** | El cliente del gremio (`DemostracionPuente`), que crea combinaciones de tipo + canal y solo llama a `enviar(destinatario, mensaje)`. |
| **Escenarios de la demostración** | **Básica + consola**, **básica + correo**, **urgente + consola** y **urgente + correo** (las 4 combinaciones pedidas), un **canal nuevo** (pergamino) que funciona con los dos tipos sin clases nuevas, la comparación **suma frente a producto** y el **costo** de la separación en un sistema simple. |

---

## 💡 Patrón aplicado

> El patrón **Bridge** (puente) **desacopla una abstracción de su implementación** para que las dos puedan **variar de forma independiente**. La abstracción mantiene una **referencia** a la interfaz de implementación (el «puente») y **delega** en ella por **composición**, en lugar de heredar de una implementación concreta.

| Rol del patrón | Clase | Archivo |
|---|---|---|
| **Abstracción** | `Notificacion` | [Notificacion.java](codigo-fuente/src/rpg/patrones/puente/abstraccion/Notificacion.java) |
| **Abstracción refinada** | `NotificacionBasica` | [NotificacionBasica.java](codigo-fuente/src/rpg/patrones/puente/abstraccion/NotificacionBasica.java) |
| **Abstracción refinada** | `NotificacionUrgente` | [NotificacionUrgente.java](codigo-fuente/src/rpg/patrones/puente/abstraccion/NotificacionUrgente.java) |
| **Implementador** | `CanalDeSalida` | [CanalDeSalida.java](codigo-fuente/src/rpg/patrones/puente/implementacion/CanalDeSalida.java) |
| **Implementador concreto** | `CanalConsola` | [CanalConsola.java](codigo-fuente/src/rpg/patrones/puente/implementacion/CanalConsola.java) |
| **Implementador concreto** | `CanalCorreo` | [CanalCorreo.java](codigo-fuente/src/rpg/patrones/puente/implementacion/CanalCorreo.java) |
| Implementador concreto (agregado después) | `CanalPergamino` | [CanalPergamino.java](codigo-fuente/src/rpg/patrones/puente/implementacion/CanalPergamino.java) |
| Cliente | `DemostracionPuente` | [DemostracionPuente.java](codigo-fuente/src/rpg/patrones/puente/DemostracionPuente.java) |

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

---

## 🧭 Roles de abstracción e implementación y el costo de la separación

### Rol de la abstracción

La **abstracción** es lo que usa el cliente: `Notificacion` y sus
**abstracciones refinadas** `NotificacionBasica` y `NotificacionUrgente`.
Responde a la pregunta **«¿qué se comunica?»**: el asunto, el tono (mayúsculas y
plazo en la urgente) y cuántos envíos se hacen (la urgente manda aviso +
recordatorio). **No sabe** por dónde sale el mensaje: solo conoce la interfaz
`CanalDeSalida`, que recibe en el constructor y guarda en el campo
`protected final CanalDeSalida canal`.

### Rol de la implementación

La **implementación** es la interfaz `CanalDeSalida` (el **implementador**) y
sus clases concretas `CanalConsola`, `CanalCorreo` y `CanalPergamino`.
Responde a **«¿cómo sale el mensaje?»** con una operación de bajo nivel,
`entregar(destinatario, asunto, cuerpo)`, que no sabe nada de avisos básicos
o urgentes.

### El puente: composición y delegación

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

### El costo de añadir esta separación en un sistema simple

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

---

## 📁 Estructura de carpetas

```text
📦 Bridge/
│
├── 📘 README.md                          ← este documento
├── 📏 CLAUDE.md                          ← reglas comunes para los agentes de IA
├── 🙈 .gitignore / .gitattributes
│
├── 🤖 .claude/                           ← implementación del flujo agéntico
│   ├── agents/                           ← los 5 agentes especializados
│   │   ├── analista-de-patrones.md
│   │   ├── desarrollador-java.md
│   │   ├── probador-java.md
│   │   ├── documentador-tecnico.md
│   │   └── revisor-de-calidad.md
│   └── commands/
│       └── construir-caso-de-uso.md      ← orquestador: /construir-caso-de-uso
│
├── ☕ codigo-fuente/                      ← CÓDIGO JAVA
│   └── src/rpg/
│       ├── Principal.java                ← punto de entrada (main)
│       ├── utilidades/
│       │   └── Consola.java              ← formato de la salida por consola
│       └── patrones/puente/        ← CLASES DEL PATRÓN
│           ├── abstraccion/                      ← LADO DE LA ABSTRACCIÓN (qué se comunica)
│           │   ├── Notificacion.java             ← «Abstracción»: guarda el canal (puente)
│           │   ├── NotificacionBasica.java       ← «Abstracción refinada»
│           │   ├── NotificacionUrgente.java      ← «Abstracción refinada»
│           ├── implementacion/                   ← LADO DE LA IMPLEMENTACIÓN (cómo sale)
│           │   ├── CanalDeSalida.java            ← «Implementador» (interfaz)
│           │   ├── CanalConsola.java             ← «Implementador concreto»
│           │   ├── CanalCorreo.java              ← «Implementador concreto»
│           │   ├── CanalPergamino.java           ← «Implementador concreto» extra
│           ├── DemostracionPuente.java           ← «Cliente»: ejecuta el caso de uso
│
├── 🧪 pruebas/                           ← PRUEBAS AUTOMÁTICAS
│   └── src/rpg/pruebas/
│       ├── Verificador.java              ← mini marco de pruebas (sin dependencias)
│       ├── PruebasPuente.java            ← pruebas del patrón
│       └── EjecutorDePruebas.java        ← ejecuta las pruebas
│
├── 📚 docs/                              ← DOCUMENTACIÓN Y ENTREGABLES
│   ├── flujo_agentico.md                 ← flujo de trabajo asistido (entregable 4)
│   ├── infografia_patron.png             ← infografía del patrón (entregable 6)
│   ├── uml/                              ← diagramas UML, solo SVG (entregable 5)
│   │   ├── diagrama-clases.svg
│   │   └── diagrama-secuencia.svg
│   ├── README.md                         ← índice de la documentación
│   ├── bridge.md                         ← el patrón explicado a fondo
│   ├── diagramas-uml.md                  ← notación de los diagramas
│   ├── guia-de-ejecucion.md              ← requisitos y solución de problemas
│   ├── pruebas.md                        ← estrategia y resultados
│   ├── fuentes/
│   │   └── infografia_patron.svg         ← fuente editable de la infografía
│   └── flujo_agentico/                   ← material de apoyo del flujo agéntico
│       ├── bitacora.md                   ← registro de ejecuciones y correcciones
│       ├── diagrama-flujo-agentico.svg / .png
│       ├── especificaciones/bridge.md
│       └── plantillas/especificacion-caso-de-uso.md
│
└── ⚙️ scripts/                            ← AUTOMATIZACIÓN
    ├── compilar.ps1 / compilar.sh
    ├── ejecutar.ps1 / ejecutar.sh
    ├── probar.ps1   / probar.sh
    └── generar-imagenes.ps1              ← exporta la infografía SVG a PNG
```

> La carpeta `bin/` se crea al compilar y no se sube al repositorio.

---

## 🧰 Requisitos

- **JDK 17 o superior** (probado con OpenJDK 26). `java -version` y `javac -version` deben funcionar.
- No se necesita Maven, Gradle, ninguna librería externa ni conexión a internet.
- Opcional: PowerShell (Windows) o Bash (Linux, macOS o Git Bash) para los scripts.

---

## 🚀 Instrucciones para ejecutar

Desde la carpeta raíz del proyecto:

**Windows (PowerShell)**
```powershell
.\scripts\ejecutar.ps1     # compila y ejecuta el caso de uso
.\scripts\probar.ps1       # compila y ejecuta las pruebas
```

**Linux / macOS / Git Bash**
```bash
./scripts/ejecutar.sh
./scripts/probar.sh
```

**Manual (sin scripts)**
```bash
javac -encoding UTF-8 -d bin/app $(find codigo-fuente/src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp bin/app rpg.Principal
```

Si PowerShell bloquea los scripts: `powershell -ExecutionPolicy Bypass -File .\scripts\ejecutar.ps1`.
Más detalles en la [guía de ejecución](docs/guia-de-ejecucion.md).

### Salida del programa

La demostración arma las **cuatro combinaciones pedidas** (básica/urgente × consola/correo) con las mismas clases, agrega un **tercer canal** sin tocar las notificaciones, compara el número de clases y muestra el costo de la separación.

```text
======================================================================
  PATRÓN BRIDGE  -  AVISAR A LOS AVENTUREROS DEL GREMIO
======================================================================

  Dos jerarquías independientes unidas por composición
----------------------------------------------------------------------
   * Abstracción: Notificacion -> NotificacionBasica, NotificacionUrgente
   * Implementación: CanalDeSalida -> CanalConsola, CanalCorreo
   * Cada notificación recibe su canal en el constructor y delega en él.

  Cuatro combinaciones sin una clase por pareja
----------------------------------------------------------------------
   [1] new NotificacionBasica(new CanalConsola(...))    -> notificación básica por consola
         [CONSOLA] aria | Aviso del gremio | La misión del bosque empieza al amanecer
   [2] new NotificacionBasica(new CanalCorreo(...))     -> notificación básica por correo
         [CORREO]  Para: borin@gremio.reino | Asunto: Aviso del gremio | Tu espada está lista en la forja
   [3] new NotificacionUrgente(new CanalConsola(...))   -> notificación urgente por consola
         [CONSOLA] aria | ¡URGENTE! | UN DRAGÓN ATACA LA ALDEA DEL NORTE (responde antes de 1 hora)
         [CONSOLA] aria | Recordatorio urgente | Sigue pendiente: Un dragón ataca la aldea del norte
   [4] new NotificacionUrgente(new CanalCorreo(...))    -> notificación urgente por correo
         [CORREO]  Para: borin@gremio.reino | Asunto: ¡URGENTE! | EL PUENTE DEL RÍO SE DERRUMBA (responde antes de 1 hora)
         [CORREO]  Para: borin@gremio.reino | Asunto: Recordatorio urgente | Sigue pendiente: El puente del río se derrumba
   * Entregas por consola: 3 · entregas por correo: 3 (la urgente envía aviso + recordatorio).

  Agregar un canal nuevo sin tocar las notificaciones
----------------------------------------------------------------------
   [5] new NotificacionUrgente(new CanalPergamino())     -> notificación urgente por pergamino
         [PERGAMINO en el tablón] «¡URGENTE!» para cael: SE BUSCA CURANDERO PARA LA EXPEDICIÓN (responde antes de 1 hora)
         [PERGAMINO en el tablón] «Recordatorio urgente» para cael: Sigue pendiente: Se busca curandero para la expedición
   [6] new NotificacionBasica(new CanalPergamino())      -> notificación básica por pergamino
         [PERGAMINO en el tablón] «Aviso del gremio» para cael: El mercado abre el sábado

  Clases necesarias: suma frente a producto
----------------------------------------------------------------------
   * Sin Bridge (una subclase por pareja): 2 x 3 = 6 clases (NotificacionUrgentePorCorreo, NotificacionBasicaPorConsola...).
   * Con Bridge: 2 + 3 = 5 clases concretas (+ 2 tipos base) y cualquier combinación en ejecución.

  El costo de la separación en un sistema simple
----------------------------------------------------------------------
   * Con 1 tipo y 1 canal bastaría 1 clase; con Bridge hacen falta 4 piezas:
   * Notificacion + NotificacionBasica + CanalDeSalida + CanalConsola.
   * Cada aviso pasa por una llamada indirecta más (notificación -> canal).

Fin de la aventura. ¡Gracias por jugar en el Reino de Patrones!
```

---

## 📐 Diagramas UML

Se entregan **únicamente en formato SVG** dentro de [`docs/uml/`](docs/uml/).

| Diagrama de clases (roles del patrón) | Diagrama de secuencia (caso de uso) |
|:-:|:-:|
| [<img src="docs/uml/diagrama-clases.svg" width="420">](docs/uml/diagrama-clases.svg) | [<img src="docs/uml/diagrama-secuencia.svg" width="420">](docs/uml/diagrama-secuencia.svg) |

Notación explicada en [docs/diagramas-uml.md](docs/diagramas-uml.md).

---

## 🧪 Pruebas

**10 pruebas superadas · 0 fallidas** · compilación con `javac -Xlint:all` sin avisos.

- ✅ La abstracción guarda una referencia final a la interfaz de implementación
- ✅ Las abstracciones refinadas no conocen ningún canal concreto
- ✅ Básica + consola: una línea escrita en la consola
- ✅ Básica + correo: un correo en la bandeja de salida
- ✅ Urgente + consola: aviso en mayúsculas y recordatorio
- ✅ Urgente + correo: dos correos con asunto urgente
- ✅ Un canal nuevo funciona con las notificaciones existentes
- ✅ La misma instancia de canal se comparte entre tipos de notificación
- ✅ No existe una clase por combinación: solo 2 abstracciones y 3 implementaciones
- ✅ Validaciones: canal nulo, destinatario o mensaje vacíos

Detalle y resultado completo en [docs/pruebas.md](docs/pruebas.md).

---

## 🤖 Flujo agéntico

El proyecto incluye un **flujo agéntico para Claude Code**: un orquestador
(`/construir-caso-de-uso`) coordina a **5 agentes especializados** (analista,
desarrollador, probador, documentador y revisor), y el **equipo valida** cada
resultado antes de entregarlo.

![Flujo agéntico](docs/flujo_agentico/diagrama-flujo-agentico.png)

Objetivo, entradas, pasos, agentes y herramientas, archivos generados y
validación humana: **[docs/flujo_agentico.md](docs/flujo_agentico.md)**.

---

## 📚 Documentación

| Documento | Contenido |
|---|---|
| [docs/flujo_agentico.md](docs/flujo_agentico.md) | Flujo de trabajo asistido por IA y validación humana |
| [docs/uml/](docs/uml/) | Diagrama de clases y diagrama de secuencia (SVG) |
| [docs/infografia_patron.png](docs/infografia_patron.png) | Infografía: definición, funcionamiento, cuándo usarlo, ventajas y limitaciones |
| [docs/bridge.md](docs/bridge.md) | Definición, caso de uso, participantes, código, ventajas y limitaciones |
| [docs/guia-de-ejecucion.md](docs/guia-de-ejecucion.md) | Requisitos, ejecución y solución de problemas |
| [docs/pruebas.md](docs/pruebas.md) | Estrategia de pruebas y resultados |
| [CLAUDE.md](CLAUDE.md) | Reglas comunes que respetan todos los agentes |

---

## ✅ Cumplimiento de la tarea

**Criterios de aceptación del patrón Bridge**

| Criterio | Dónde se cumple |
|---|---|
| La abstracción mantiene una referencia a la interfaz de implementación y delega en ella mediante composición | [Notificacion.java](codigo-fuente/src/rpg/patrones/puente/abstraccion/Notificacion.java): `protected final CanalDeSalida canal` recibido en el constructor; las refinadas llaman a `canal.entregar(...)`. Prueba «la abstracción guarda una referencia final…» |
| Incluye al menos dos variantes de abstracción y dos implementaciones concretas | 2 abstracciones refinadas (`NotificacionBasica`, `NotificacionUrgente`) y 3 implementaciones (`CanalConsola`, `CanalCorreo`, `CanalPergamino`) |
| La ejecución demuestra al menos cuatro combinaciones de forma independiente, sin una clase especializada para cada pareja | [Salida del programa](#salida-del-programa): pasos 1–4 (básica/urgente × consola/correo) y 5–6 con el pergamino; no existe ninguna clase por pareja (prueba «no existe una clase por combinación…») |
| En el README explica los roles de abstracción e implementación y el costo de añadir esta separación en un sistema simple | Sección [Roles de abstracción e implementación y el costo de la separación](#-roles-de-abstracción-e-implementación-y-el-costo-de-la-separación) |

**Entregables obligatorios**

| # | Entregable | Dónde |
|:-:|---|---|
| 1 | URL del repositorio Git | <https://github.com/ManuelPCMX/Bridge> |
| 2 | Código Java ejecutable, organizado en carpetas y en español | [`codigo-fuente/`](codigo-fuente/), [`pruebas/`](pruebas/), [`scripts/`](scripts/) |
| 3 | README con problema, caso de uso, patrón, estructura, requisitos y ejecución | Este archivo |
| 4 | `docs/flujo_agentico.md` | [docs/flujo_agentico.md](docs/flujo_agentico.md) |
| 5 | UML de clases y de secuencia, solo SVG, en `docs/uml/` | [docs/uml/](docs/uml/) |
| 6 | `docs/infografia_patron.png` | [docs/infografia_patron.png](docs/infografia_patron.png) |

---

## 🔧 Tecnologías y referencias

**Tecnologías:** Java 17+ (OpenJDK 26) · PowerShell / Bash · SVG · Git · Claude Code (agentes y comandos).

**Referencias**
- Gamma, E., Helm, R., Johnson, R. y Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*, «Bridge». Addison-Wesley.
- Freeman, E. y Robson, E. (2020). *Head First Design Patterns* (2.ª ed.), apéndice «Bridge». O'Reilly.
- Refactoring.Guru. *Bridge*. https://refactoring.guru/es/design-patterns/bridge

---

<p align="center">⚔️ Reino de Patrones · Patrón Bridge · Ingeniería de Software</p>
