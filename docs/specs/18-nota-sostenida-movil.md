# SPEC-MOBILE-SUSTAIN-01: Nota sostenida del móvil

- **Historia:** [US-MOBILE-SUSTAIN-01](../stories/US-MOBILE-SUSTAIN-01-nota-sostenida-movil.md)
- **Estado de implementación:** Implementada; validación de sonido físico pendiente
- **Estado de revisión:** Approved
- **Aprobado por:** Usuario solicitante, 2026-12-01
- **Revisión del profesor:** Pendiente

## Alcance y reglas

Cambiar únicamente el ciclo de vida de las notas del instrumento móvil. El
protocolo TCP de sensores conserva sus seis números y su frecuencia de envío.
Se mantienen el umbral de movimiento, el umbral de giro, el rearme y el rango
MIDI ya definidos en [SPEC-INST-01](06-instrumento-android-sockets.md).

- Al detectar el primer movimiento válido de una conexión, iniciar la nota
  seleccionada con un synth sostenido.
- No terminar la nota por temporizador mientras siga activa esa conexión.
- Un giro que cambie la nota seleccionada termina la nota anterior e inicia la
  nueva. Los giros que no cambien la nota en los límites MIDI no deben dejar
  una nota apagada ni iniciar una nota duplicada.
- La falta de movimiento posterior no termina ni repite la nota.
- Al desconectar, al fallar la conexión o al cerrar la actividad, terminar la
  nota activa exactamente una vez.
- El piano de las notas cortas de otros instrumentos conserva su synth y
  comportamiento actuales. La nota móvil sostenida requiere un synth OSC
  separado o un modo de gate equivalente, compatible con inicio y liberación.
- Las grabaciones y su reproducción deben conservar inicio y terminación de
  la nota sostenida si los comandos móviles se publican al bus de instrumentos.

## Criterios de aceptación

1. Las pruebas verifican una única nota activa después del primer movimiento.
2. Una muestra de giro que cambia altura produce liberación anterior e inicio
   nuevo, en ese orden.
3. Muestras de reposo y movimiento repetido no generan notas o liberaciones
   adicionales mientras la nota sostenida siga activa.
4. La desconexión libera la nota incluso tras errores de red y no afecta otros
   instrumentos.
5. El synth corto existente sigue usando su duración configurada y las pruebas
   existentes mantienen su resultado.
6. Se documentan la compilación, las pruebas ejecutadas y la prueba física
   pendiente o realizada, sin inferir sonido a partir de un envío UDP.

## Verificación

Usar reloj/muestras y emisores OSC simulados para probar el ciclo de vida. La
confirmación de sonido sostenido y los cambios de timbre requieren evaluación
manual en SuperCollider con un teléfono real.

## Verificación realizada

El 2026-12-01 se ejecutó `mvn -B test`: 111 pruebas, cero fallos, cero errores
y una omisión por las condiciones de la prueba de bibliotecas nativas.
Compilaron y pasaron las pruebas del ciclo OSC de `pianoSostenido`, liberación
al desconectar, grabación, reproducción y cierre seguro si falta un comando
final. No se afirma una prueba auditiva física.
El servidor SuperCollider actualizado y la app Swing quedaron iniciados; el
teléfono debe reconectarse al servidor para la validación auditiva.
