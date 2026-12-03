# US-MOBILE-SUSTAIN-01: Nota sostenida del móvil

- **Estado de implementación:** Implementada; validación de sonido físico pendiente
- **Estado de revisión:** Approved
- **Aprobado por:** Usuario solicitante, 2026-12-01
- **Revisión del profesor:** Pendiente
- **Spec relacionada:** [SPEC-MOBILE-SUSTAIN-01](../specs/18-nota-sostenida-movil.md)

## Objetivo y alcance

Permitir que el instrumento Android mantenga una nota de piano sonando después
del primer movimiento, hasta que el usuario gire el teléfono para seleccionar
otra nota. Al desconectar o cerrar la app, la nota sostenida debe liberarse.
Conservar los umbrales de gesto y el rango de notas existentes.

## Criterios de aceptación

1. El primer movimiento válido inicia la nota seleccionada y esta no termina
   por una duración fija mientras el usuario mantiene la conexión.
2. Un giro válido a una nota diferente libera la nota anterior e inicia la
   nueva sin dejar notas sostenidas.
3. La nota permanece sostenida si el teléfono queda quieto; nuevos movimientos
   no vuelven a disparar la misma nota.
4. Desconectar el teléfono libera la nota activa; desconectar antes de iniciar
   una nota no envía una liberación espuria.
5. Se conserva el comportamiento de gestos y rango MIDI actuales.
6. Las pruebas automatizadas verifican inicio, cambio, permanencia y cierre de
   nota sin requerir un dispositivo o un servidor SuperCollider reales.
7. Se documentan por separado las pruebas automatizadas y la validación física.

## Resultado y verificaciones

Implementados inicio al primer movimiento, cambio de nota al girar, gate-off al
desconectar y compatibilidad con grabaciones/reproducción.

`mvn -B test` terminó con `BUILD SUCCESS`: 111 pruebas automatizadas, sin
fallos ni errores; una prueba de bibliotecas nativas se omitió por sus
condiciones de entorno. Incluye mensajes OSC de inicio y fin, liberación al
interrumpir reproducción y grabación de límites de notas sostenidas.
SuperCollider se reinició con `pianoSostenido` cargado. No verifica el sonido
percibido; falta la prueba auditiva con el teléfono conectado.
