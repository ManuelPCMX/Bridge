---
description: Orquesta el flujo agéntico completo para construir el caso de uso del patrón Bridge (análisis, código, pruebas, documentación y revisión).
argument-hint: [temática]   ej.: rpg
---

# Orquestador del flujo agéntico · Patrón Bridge

Construye (o reconstruye) el caso de uso del patrón **Bridge**
con la temática **$ARGUMENTS** (si no se indica, usa «videojuego de rol (RPG)»)
siguiendo este flujo. Usa la herramienta Agent para delegar en cada subagente
de `.claude/agents/` y **no avances al paso siguiente hasta que el actual esté
aprobado**.

## Paso 1 · Análisis 🔍
Invoca a **analista-de-patrones** con el patrón Bridge y la temática.
La especificación debe tener **dos variantes de abstracción**, **dos o más implementaciones** y la lista de combinaciones a demostrar.
Resultado esperado: `docs/flujo_agentico/especificaciones/bridge.md`.

## Paso 2 · Desarrollo 👨‍💻
Invoca a **desarrollador-java** con la ruta de la especificación.
Resultado esperado: código en `codigo-fuente/src/rpg/patrones/puente/`, compilado sin avisos.
La abstracción solo puede depender de la interfaz del implementador y no puede existir una clase por pareja.

## Paso 3 · Pruebas 🧪
Invoca a **probador-java**. Las pruebas deben cubrir las cuatro combinaciones y comprobar por reflexión la referencia de la abstracción a la interfaz.
- Si el informe es ❌ **FALLOS** → vuelve al Paso 2 pasando el informe al
  desarrollador. Máximo **3 vueltas**; si siguen los fallos, detente e informa
  al usuario.

## Paso 4 · Documentación 📝
Invoca a **documentador-tecnico**: diagramas UML (solo SVG), infografía (con íconos e
ilustraciones), documento `.md`, PNG y README (que debe explicar los roles de abstracción e implementación y el costo de añadir esta separación en un sistema simple).

## Paso 5 · Revisión ✅
Invoca a **revisor-de-calidad**.
- Si responde ❌ **CAMBIOS NECESARIOS** → envía cada cambio al agente
  responsable indicado y repite la revisión (máximo 2 vueltas).

## Cierre
Muestra al usuario:
1. Tabla de archivos creados por tipo (código, pruebas, diagramas, docs).
2. Resultado de las pruebas (superadas / fallidas).
3. Registra la ejecución en `docs/flujo_agentico/bitacora.md` (fecha, vueltas de
   corrección y resultado).
