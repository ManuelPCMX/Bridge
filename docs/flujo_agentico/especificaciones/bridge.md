# Especificación de caso de uso · Bridge

> Elaborada por el agente **analista-de-patrones** a partir de la plantilla
> [`especificacion-caso-de-uso.md`](../plantillas/especificacion-caso-de-uso.md).

## 1. Datos generales
| Campo | Valor |
|---|---|
| Patrón | Bridge |
| Temática | Videojuego de rol (RPG) «Reino de Patrones» |
| Caso de uso | Avisar a los aventureros del gremio |
| Paquete Java | `rpg.patrones.puente` |

## 2. Problema
El gremio envía avisos básicos y urgentes por consola y por correo. Con herencia haría falta una subclase por cada pareja tipo + canal.

## 3. Solución con el patrón
Separar dos jerarquías: `Notificacion` (abstracción) guarda un `CanalDeSalida` (implementador) y delega en él; cualquier tipo se combina con cualquier canal en el constructor.

## 4. Clases y roles
| Clase | Tipo | Rol en el patrón | Responsabilidad |
|---|---|---|---|
| `Notificacion` | clase abstracta | Abstracción | Guarda el canal y define `enviar` |
| `NotificacionBasica` | clase | Abstracción refinada | Un aviso informativo |
| `NotificacionUrgente` | clase | Abstracción refinada | Aviso en mayúsculas + recordatorio |
| `CanalDeSalida` | interfaz | Implementador | `entregar(destinatario, asunto, cuerpo)` |
| `CanalConsola` | clase | Implementador concreto | Escribe en la consola |
| `CanalCorreo` | clase | Implementador concreto | Correo simulado en bandeja de salida |
| `CanalPergamino` | clase | Implementador concreto | Pergamino en el tablón (extensión) |
| `DemostracionPuente` | clase | Cliente | Combina y ejecuta |

## 5. Flujo del caso de uso (demostración)
1. Crear los canales de consola y correo.
2. Enviar básica + consola, básica + correo, urgente + consola y urgente + correo.
3. Mostrar cuántas entregas hizo cada canal.
4. Agregar `CanalPergamino` y usarlo con los dos tipos sin clases nuevas.
5. Comparar 2 × 3 subclases frente a 2 + 3 clases.
6. Mostrar el costo de la separación en un sistema simple.

## 6. Casos de prueba
| # | Descripción |
|---|---|
| 1 | la abstracción guarda una referencia final a la interfaz de implementación |
| 2 | las abstracciones refinadas no conocen ningún canal concreto |
| 3 | básica + consola: una línea escrita en la consola |
| 4 | básica + correo: un correo en la bandeja de salida |
| 5 | urgente + consola: aviso en mayúsculas y recordatorio |
| 6 | urgente + correo: dos correos con asunto urgente |
| 7 | un canal nuevo funciona con las notificaciones existentes |
| 8 | la misma instancia de canal se comparte entre tipos de notificación |
| 9 | no existe una clase por combinación: solo 2 abstracciones y 3 implementaciones |
| 10 | validaciones: canal nulo, destinatario o mensaje vacíos |

## 7. Criterios de aceptación
- [x] La abstracción mantiene una referencia a la interfaz de implementación y delega en ella mediante composición
- [x] Incluye al menos dos variantes de abstracción y dos implementaciones concretas
- [x] La ejecución demuestra al menos cuatro combinaciones de forma independiente, sin una clase especializada para cada pareja
- [x] En el README explica los roles de abstracción e implementación y el costo de añadir esta separación en un sistema simple
- [x] Compila sin avisos.
- [x] Todas las pruebas pasan.
- [x] Todo el código está comentado y en español.
