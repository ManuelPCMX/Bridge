# 🤖 Flujo agéntico · Patrón Bridge

Este documento describe el **flujo de trabajo asistido por IA** con el que se
construyó el caso de uso **Avisar a los aventureros del gremio** del patrón Bridge
en el videojuego de rol «Reino de Patrones». También explica qué parte valida
el equipo.

![Diagrama del flujo agéntico](flujo_agentico/diagrama-flujo-agentico.png)

---

## 1. Objetivo

Construir, con apoyo de agentes de IA y bajo supervisión del equipo, un caso de
uso en Java del patrón **Bridge** que:

- Separe los **tipos de notificación** (abstracción) de los **canales de salida** (implementación).
- Use **composición y delegación**: la notificación guarda un `CanalDeSalida`.
- Demuestre **cuatro combinaciones** sin una clase por pareja y la extensión con un canal nuevo.
- Explique los roles y el **costo** de la separación en un sistema simple.
- Quede **probado, documentado** (README, UML en SVG, infografía) y **revisado**
  contra los criterios de aceptación de la tarea.

## 2. Entradas

| Entrada | Descripción |
|---|---|
| Enunciado de la tarea | Caso de uso («En un sistema de notificaciones, combinar tipos de notificación (básica y urgente) con canales de salida (correo y consola) usando Bridge para separar la abstracción de la implementación, de modo que ambas varíen sin crear una clase por cada combinación.»), criterios de aceptación de Bridge y lista de entregables obligatorios. |
| Patrón y temática | Patrón **Bridge** · temática **videojuego de rol (RPG)** (argumento del comando: `rpg`). |
| Proyectos anteriores | Los repositorios de los demás patrones del mismo RPG (Adapter, Decorator, Composite, Business Delegate…): estructura de carpetas, scripts, estilo visual y agentes. |
| Indicaciones del equipo | Cada actividad en su propia carpeta y repositorio con el nombre del patrón; mantener el proyecto «Reino de Patrones»; infografía con íconos e ilustraciones. |
| Reglas del proyecto | [`CLAUDE.md`](../CLAUDE.md): todo en español, Javadoc, reglas del patrón, rutas de cada entregable y definición de «terminado». |
| Plantilla de especificación | [`flujo_agentico/plantillas/especificacion-caso-de-uso.md`](flujo_agentico/plantillas/especificacion-caso-de-uso.md) |
| Definición de los agentes | [`.claude/agents/`](../.claude/agents/) y el orquestador [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) |

## 3. Pasos

| # | Etapa | Responsable | Entrada | Salida | Si falla… |
|---|---|---|---|---|---|
| 1 | Análisis | agente `analista-de-patrones` | patrón + temática + enunciado | especificación del caso de uso | — |
| 2 | Desarrollo | agente `desarrollador-java` | especificación | código en `codigo-fuente/` | — |
| 3 | Pruebas | agente `probador-java` | código | pruebas + informe | vuelve al paso 2 (máx. 3 veces) |
| 4 | Documentación | agente `documentador-tecnico` | código aprobado | UML (SVG), infografía, documentos, README | — |
| 5 | Revisión automática | agente `revisor-de-calidad` | todo lo anterior | APROBADO / cambios | vuelve al agente responsable (máx. 2 veces) |
| 6 | **Validación humana** | **equipo** | todos los entregables | aprobación final y commit | se pide la corrección y se repite el paso correspondiente |

Para ejecutar el flujo, abre la carpeta del proyecto en VS Code con la extensión
**Claude Code** (o en la terminal con `claude`) y escribe:

```text
/construir-caso-de-uso rpg
```

> **Cómo se construyó esta versión:** Claude Code la elaboró en una sesión de
> trabajo directa, siguiendo estas mismas fases en orden (análisis → desarrollo
> → pruebas → documentación → revisión), sin lanzar el comando. Lo que ocurrió
> en cada fase está en la [bitácora](flujo_agentico/bitacora.md).

## 4. Agentes y herramientas utilizadas

| Agente / herramienta | Archivo | Uso |
|---|---|---|
| 🧭 Orquestador | [`.claude/commands/construir-caso-de-uso.md`](../.claude/commands/construir-caso-de-uso.md) | Comando `/construir-caso-de-uso`: coordina a los agentes en orden |
| 🔍 Analista | [`.claude/agents/analista-de-patrones.md`](../.claude/agents/analista-de-patrones.md) | Diseña el caso de uso, las clases y las pruebas |
| 👨‍💻 Desarrollador | [`.claude/agents/desarrollador-java.md`](../.claude/agents/desarrollador-java.md) | Escribe el código Java comentado en español |
| 🧪 Probador | [`.claude/agents/probador-java.md`](../.claude/agents/probador-java.md) | Escribe y ejecuta las pruebas |
| 📝 Documentador | [`.claude/agents/documentador-tecnico.md`](../.claude/agents/documentador-tecnico.md) | Diagramas UML en SVG, infografía y documentos |
| ✅ Revisor | [`.claude/agents/revisor-de-calidad.md`](../.claude/agents/revisor-de-calidad.md) | Verifica la lista de control de la tarea |
| Claude Code (modelo Claude) | — | Asistente de IA que ejecuta los agentes |
| JDK 17+ (`javac`, `java`) | [`scripts/`](../scripts/) | Compilar (`-Xlint:all`), ejecutar la demo y correr las pruebas |
| Node.js (script auxiliar) | — | Generar los SVG (UML e infografía) con la misma maqueta de los demás patrones |
| Microsoft Edge sin ventana | [`scripts/generar-imagenes.ps1`](../scripts/generar-imagenes.ps1) | Exportar la infografía SVG a PNG y revisar visualmente los diagramas |
| Git y GitHub (`git`, `gh`) | — | Control de versiones y entrega del repositorio |

## 5. Archivos generados

| Tipo | Archivos |
|---|---|
| Especificación | [`docs/flujo_agentico/especificaciones/bridge.md`](flujo_agentico/especificaciones/bridge.md) |
| Código Java | [`Notificacion.java`](../codigo-fuente/src/rpg/patrones/puente/abstraccion/Notificacion.java), [`NotificacionBasica.java`](../codigo-fuente/src/rpg/patrones/puente/abstraccion/NotificacionBasica.java), [`NotificacionUrgente.java`](../codigo-fuente/src/rpg/patrones/puente/abstraccion/NotificacionUrgente.java), [`CanalDeSalida.java`](../codigo-fuente/src/rpg/patrones/puente/implementacion/CanalDeSalida.java), [`CanalConsola.java`](../codigo-fuente/src/rpg/patrones/puente/implementacion/CanalConsola.java), [`CanalCorreo.java`](../codigo-fuente/src/rpg/patrones/puente/implementacion/CanalCorreo.java), [`CanalPergamino.java`](../codigo-fuente/src/rpg/patrones/puente/implementacion/CanalPergamino.java), [`DemostracionPuente.java`](../codigo-fuente/src/rpg/patrones/puente/DemostracionPuente.java), [`Principal.java`](../codigo-fuente/src/rpg/Principal.java), [`Consola.java`](../codigo-fuente/src/rpg/utilidades/Consola.java) |
| Pruebas | [`pruebas/src/rpg/pruebas/`](../pruebas/src/rpg/pruebas/) (`PruebasPuente`, `Verificador`, `EjecutorDePruebas`) |
| UML (solo SVG) | [`docs/uml/diagrama-clases.svg`](uml/diagrama-clases.svg), [`docs/uml/diagrama-secuencia.svg`](uml/diagrama-secuencia.svg) |
| Infografía | [`docs/infografia_patron.png`](infografia_patron.png) (fuente editable: [`docs/fuentes/infografia_patron.svg`](fuentes/infografia_patron.svg)) |
| Documentación | [`README.md`](../README.md), [`docs/bridge.md`](bridge.md), [`docs/guia-de-ejecucion.md`](guia-de-ejecucion.md), [`docs/pruebas.md`](pruebas.md), [`docs/diagramas-uml.md`](diagramas-uml.md) |
| Registro | [`docs/flujo_agentico/bitacora.md`](flujo_agentico/bitacora.md) |
| Scripts | [`scripts/`](../scripts/) (compilar, ejecutar, probar, generar imágenes) |

## 6. Validación humana

La IA propone y el **equipo decide**. Todo lo que generan los agentes se trata
como un borrador hasta que una persona lo revisa.

**Decisiones que tomó el equipo antes de generar**

| Decisión | Cómo se aplicó |
|---|---|
| Cada actividad va en su propia carpeta y repositorio, con el nombre del patrón | Carpeta y repositorio `Bridge`, con la misma estructura, scripts y agentes que los demás patrones |
| El caso de uso debe pertenecer al mismo proyecto personal, el RPG «Reino de Patrones» | Los avisos son del **gremio de aventureros** del RPG (misiones, forja, dragones); los canales pedidos (consola y correo) se mantienen y se añade un pergamino temático |
| La infografía debe tener íconos, imágenes o elementos llamativos, no solo texto | La infografía combina íconos con una ilustración propia del patrón (sección «Así se ve») |

**Lista de control del equipo antes de entregar** (marcar al revisar)

- [ ] Confirmar que `Notificacion` solo depende de `CanalDeSalida` y que no hay clases por combinación.
- [ ] Ejecutar `scripts/ejecutar.ps1` y comprobar los pasos 1–4 (cuatro combinaciones) y 5–6 (canal nuevo).
- [ ] Revisar que el README explica los roles y el costo de la separación.
- [ ] Ejecutar `scripts/probar.ps1`: 10 pruebas superadas, 0 fallidas, sin avisos de compilación.
- [ ] Comparar los nombres de clases y métodos de los SVG de `docs/uml/` con el código.
- [ ] Revisar y ajustar la infografía (definición, funcionamiento, cuándo usarlo, ventajas y limitaciones).
- [ ] Confirmar que el repositorio de GitHub está actualizado y entregar su URL en Classroom.

> **Criterio del equipo:** solo se hace commit después de compilar, ejecutar,
> probar y leer el resultado.
