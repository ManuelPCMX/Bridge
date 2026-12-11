# 🧪 Pruebas · Patrón Bridge

## Estrategia
- **Pruebas unitarias automáticas** escritas en Java puro.
- Se usa un **mini marco de pruebas propio** ([Verificador.java](../pruebas/src/rpg/pruebas/Verificador.java))
  para no depender de JUnit ni de descargas: el proyecto se prueba solo con el JDK.
- Prueban las **cuatro combinaciones** pedidas y el canal adicional, revisando lo que cada canal realmente entregó.
- La consola se prueba con un `PrintStream` en memoria para comprobar lo escrito sin ensuciar la salida.
- Usan **reflexión** para verificar que la abstracción guarda un campo `final` del tipo `CanalDeSalida` y que no depende de canales concretos.
- [EjecutorDePruebas.java](../pruebas/src/rpg/pruebas/EjecutorDePruebas.java) termina con
  código de salida `0` si todo pasa y `1` si algo falla (útil para integración continua).

## Cómo ejecutarlas
```powershell
.\scripts\probar.ps1      # Windows
./scripts/probar.sh       # Linux / macOS / Git Bash
```

## Casos de prueba ([PruebasPuente.java](../pruebas/src/rpg/pruebas/PruebasPuente.java))
| # | Prueba |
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

## Último resultado
Ejecutado el 11/12/2026 con OpenJDK 26 en Windows 11:
```text
PRUEBAS AUTOMÁTICAS - PATRÓN BRIDGE

== Bridge - Notificacion y CanalDeSalida ==
  [OK]    la abstracción guarda una referencia final a la interfaz de implementación
  [OK]    las abstracciones refinadas no conocen ningún canal concreto
  [OK]    básica + consola: una línea escrita en la consola
  [OK]    básica + correo: un correo en la bandeja de salida
  [OK]    urgente + consola: aviso en mayúsculas y recordatorio
  [OK]    urgente + correo: dos correos con asunto urgente
  [OK]    un canal nuevo funciona con las notificaciones existentes
  [OK]    la misma instancia de canal se comparte entre tipos de notificación
  [OK]    no existe una clase por combinación: solo 2 abstracciones y 3 implementaciones
  [OK]    validaciones: canal nulo, destinatario o mensaje vacíos

------------------------------------------------------------
Pruebas superadas: 10
Pruebas fallidas:  0
RESULTADO: TODAS LAS PRUEBAS PASARON
------------------------------------------------------------
```
Además, el código compila con `javac -Xlint:all` **sin ningún aviso**.
