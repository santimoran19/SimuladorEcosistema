# Simulador de Ecosistema — versión Swing (2ª instancia evaluativa)

Transformación del simulador de terminal de la 1ª instancia en una aplicación de escritorio con
**Swing**, arquitectura **MVC + DAO** y guardado en archivo de texto plano.
La mecánica del juego es la misma de la IE1.

## Cómo abrirlo y ejecutarlo
1. NetBeans (proyecto Java con Ant, igual que el de la IE1) y JDK 17 o superior. No usa librerías externas.
2. `File > Open Project…` y elegir la carpeta `SimuladorEcosistema`.
3. Clic derecho sobre el proyecto > **Run** (clase principal: `principal.EcosistemaMVC`). No hay rutas absolutas.
4. Para ver el diseño: abrir `src/vista/VistaPrincipal.java` y tocar la pestaña **Design**.

El estado se guarda en `ecosistema_guardado.txt` (carpeta del proyecto, ruta relativa).

## Estructura (qué hay en cada paquete)
| Paquete | Contenido | Regla que cumple |
|---|---|---|
| `modelo` | `Entidad` (abstracta), `Animal` (abstracta), `Planta`, `PlantaVenenosa`, `Conejo`, `Lobo`, `Mortal` y `Reproducible` (interfaces), `Clima` (enum), `Ecosistema`, `Estadisticas`, `Reporte`, `FabricaEntidades` | Reglas y cálculos. Sin consola, sin teclado, sin Swing. Los eventos del turno quedan en una lista (`getEventosTurno()`). |
| `dao` | `EcosistemaDAO`, `ArchivoInvalidoException` | Única clase que toca el `.txt`. Devuelve `true/false`, un objeto o lanza la excepción; no muestra nada. |
| `controlador` | `EcosistemaController` | Valida (formato, rangos, vacíos), coordina modelo y DAO, le entrega los datos a la vista. Sin Swing. |
| `vista` | `VistaPrincipal` (`.java` + `.form`) | `JFrame` hecho con el diseñador de NetBeans: 3 pantallas en un `CardLayout` (Configuración, Simulación, Reporte final) + `JMenuBar`. Sin lógica de negocio. |
| `principal` | `EcosistemaMVC` | `main`: crea las piezas, las conecta y muestra la ventana. |
| `imagenes` | `planta.png`, `conejo.png`, `lobo.png` | Íconos (`ImageIcon`) de los contadores. |

### Cambios respecto de la IE1
- `mostrarEstado()` (imprimía) → `getDetalle()` (devuelve texto) + `getTipo()`.
- `verificarMuerte()` ahora devuelve `boolean`; el `Ecosistema` guarda el evento "murió de inanición".
- `procesarTurno()` devuelve la lista de eventos del turno (antes los imprimía).
- Las estadísticas y el reporte salieron de `Ecosistema` a `Estadisticas` y `Reporte`.
- Nueva `FabricaEntidades` (mismo patrón que `FabricaAnimales` de clase) para rearmar entidades al cargar.

## Funcionalidades
- **Configuración** con los rangos de la IE1 (plantas 5–30, conejos 2–15, lobos 1–5, turnos 10–50, clima). Errores en rojo, validados en el controlador.
- **Simulación**: contadores (turno, clima, plantas, conejos, lobos), tabla de entidades vivas (la planta venenosa se muestra como "Planta venenosa"), lista de eventos del último turno, botón *Avanzar turno*.
- **Intervención** cada 3 turnos (una acción por vez): cambiar clima o agregar entidad (máx. 5 lobos en toda la simulación). La zona se habilita sola y un texto explica cuándo se puede y cuándo no.
- **Guardado automático** después de cada acción y **retoma** al abrir la app. Si el archivo no existe o está dañado la app no se rompe: avisa y empieza en Configuración.
- **Nueva simulación** (botón o menú) con confirmación si hay una en curso.
- **Reporte final** (por turnos completos o colapso): causa, turno de mayor actividad, entidad más longeva de cada tipo, lobo con más cacerías, nacimientos y muertes por tipo.
- **Bonus**: `JMenuBar` (Simulación / Reportes), `ImageIcon`, historial de población por turno y máximo/mínimo por población (también se guardan en el archivo), planta venenosa diferenciada y registrada en los eventos.

## Formato del archivo `ecosistema_guardado.txt`
Una línea por dato, campos separados por `;`:
`CLIMA`, `TURNO`, `TURNOS_TOTALES`, `LOBOS_CREADOS`, `NACIMIENTOS`, `MUERTES`, `ACTIVIDAD`, récords (`REC_*`),
`HISTORIAL` (una línea por turno), `EVENTO` (último turno) y `ENTIDAD` (una por cada entidad viva).

## Integrantes y rol
| Integrante | Parte que hizo y explica en el video |
|---|---|
| Integrante 1 - Morán Santiago | Configuración del proyecto y controlador (validaciones, coordinación entre modelo, DAO y vista) |
| Integrante 2 - García Ezequiel | Entidades del modelo (herencia, interfaces, planta venenosa) y la vista con el diseñador de NetBeans |
| Integrante 3 - Tissera Federico | `Ecosistema`, estadísticas y reporte final; main y README |
| Integrante 4 - Prado Lucas | DAO (guardar y retomar en el .txt) y documentación / Figma |

## Figma
Link: https://www.figma.com/design/C6qP2SH6plZ8F4gxFNXvZ3

Wireframes de baja fidelidad de las 3 pantallas (Configuración, Simulación, Reporte final) con sus estados:
error de validación, simulación sin datos, intervención bloqueada y confirmación de nueva simulación.
Tiene el prototipo conectado (Configuración → Simulación → Reporte). Las capturas están en `documentacion/figma/`.

**Persona:** Martín, 19 años, estudiante de primer año, no muy experto con la compu. Quiere ver qué pasa con las
poblaciones si cambia la cantidad inicial o el clima, y comparar los reportes entre partidas. A veces deja una
simulación por la mitad y la sigue otro día (por eso el guardado automático y el retomar).

**Decisiones de diseño (heurísticas de Nielsen):**
1. *Visibilidad del estado del sistema*: turno, clima y poblaciones siempre arriba; barra de estado abajo con lo último que pasó.
2. *Prevención de errores*: rango al lado de cada campo, intervención deshabilitada cuando no toca (dice cuántos turnos faltan) y confirmación antes de una simulación nueva.
3. *Consistencia y estándares*: las 3 pantallas tienen la misma estructura y el botón principal siempre va abajo a la derecha.
4. *Reconocer antes que recordar*: clima y tipo de entidad se eligen de una lista, no se escriben.

**Diferencias con la app:** en la app agregamos los íconos de planta, conejo y lobo en la tabla y en los contadores. En el wireframe no los pusimos porque era de baja fidelidad.

## Video explicativo
Link: https://drive.google.com/drive/folders/1AHHw_UYCW8Io2bnxoLwBua7iDc7H78eJ?usp=drive_link

## Desafíos encontrados
Lo que más nos costó fue sacar los `System.out.println` del modelo. En la IE1 cada clase imprimía lo que pasaba en el turno, y ahora el modelo no puede mostrar nada. Lo resolvimos guardando los eventos del turno en una lista dentro del `Ecosistema`: el controlador se la pide y se la pasa a la vista, que es la que la muestra en la `JList`.

## Uso de IA / herramientas externas
Usamos IA (Claude) como ayuda para entender cómo separar el proyecto en capas y para resolver errores puntuales. Después cada uno revisó y probó su parte. Las capturas de los prompts de cada uno están en `documentacion/Prompts/`. Estos son algunos de los prompts que usamos:

- **Morán Santiago:** "como hago para validar que lo que escriben en un jtextfield sea un numero y este entre 5 y 30? lo tengo que hacer en el controlador no en la vista"
- **García Ezequiel:** "tengo la clase planta y planta venenosa del tp anterior, como las paso al paquete modelo sin que tengan println? la profe dice que el modelo no puede imprimir nada"
- **Tissera Federico:** "en el ecosistema tengo que sacar cual fue el turno con mas actividad y la entidad mas longeva de cada tipo para el reporte final, como lo armo?"
- **Prado Lucas:** "necesito guardar la simulacion en un txt y despues poder retomarla, como hago el dao para que no se rompa si el archivo no existe o tiene cualquier cosa?"
