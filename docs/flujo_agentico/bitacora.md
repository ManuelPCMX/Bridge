# Bitácora del flujo agéntico · Patrón Bridge

Registro de cada ejecución del flujo `/construir-caso-de-uso`. El orquestador
agrega una fila al terminar.

> **Nota:** este caso de uso lo construyó Claude Code en una sesión de trabajo
> directa, siguiendo las mismas fases del flujo (análisis → desarrollo →
> pruebas → documentación → revisión), no mediante el comando. Las correcciones
> registradas abajo son las que realmente se hicieron. Las siguientes
> ejecuciones del comando agregarán sus propias filas.

| Fecha | Versión | Caso de uso | Vueltas desarrollo ↔ pruebas | Vueltas de revisión | Pruebas | Resultado |
|---|---|---|---|---|---|---|
| 11/12/2026 | 1 · RPG | Avisar a los aventureros del gremio | 1 (excepción comprobada de la reflexión en una prueba) | 1 (alineación de la salida) | 10 / 10 | ✅ Pruebas superadas · ⏳ pendiente la validación del equipo |

## Observaciones
- **Análisis**: se mantuvieron los tipos y canales del enunciado (básica/urgente, consola/correo) y se añadió `CanalPergamino` para demostrar la extensión sin clases nuevas.
- **Desarrollo**: el código se organizó en dos subpaquetes, `abstraccion` e `implementacion`, que reflejan las dos jerarquías; `CanalConsola` acepta un `PrintStream` para poder probarlo.
- **Pruebas**: la primera compilación falló porque `getDeclaredField` lanza una excepción comprobada; se reescribió la prueba recorriendo `getDeclaredFields()`.
- **Revisión**: se alinearon las columnas de los pasos en la salida de la demostración y se revisaron visualmente los SVG.
- **Total actual**: 10 pruebas, 0 fallidas; compilación con `-Xlint:all` sin avisos.
- **Pendiente**: la validación humana descrita en [`docs/flujo_agentico.md`](../flujo_agentico.md).
