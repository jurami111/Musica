# SPEC-RUNTIME-01: Entorno y ejecución completa

- **Historia:** [US-RUNTIME-01](../stories/US-RUNTIME-01-entorno-ejecucion-completo.md)
- **Estado de implementación:** Implementada parcialmente; Android Studio requiere instalación interactiva/elevada y hardware pendiente
- **Estado de revisión:** Approved
- **Aprobado por:** Usuario que solicitó la implementación, 2026-12-01
- **Revisión del profesor:** Pendiente

## Alcance y decisiones

Preparar el entorno Windows de Power Band sin modificar contratos musicales,
formatos binarios ni el comportamiento de grabación y reproducción.

### Java y Swing

- Mantener Java 17 como mínimo compatible para el proyecto Maven.
- Agregar al `pom.xml` únicamente las clasificaciones nativas necesarias para
  Windows (`windows-x86_64`) de OpenCV, JavaCPP/OpenBLAS y sus dependencias.
- Mantener la configuración de macOS existente si no afecta Windows.
- Compilar mediante Maven y lanzar `com.powerband.ui.MainWindow` con el classpath
  generado por el plugin de dependencias.

### SuperCollider

- Instalar SuperCollider si no está disponible.
- Mantener `supercollider/myband.sc` como fuente de las definiciones propias.
- Iniciar el servidor local y evaluar el archivo manualmente; no ocultar fallos
  ni declarar una reproducción exitosa sin confirmación física.

### Android

- Instalar Android Studio o una distribución mínima compatible de SDK/Gradle.
- Compilar `android-instrument` con Gradle 8.9 y SDK Android 35.
- Mantener el protocolo TCP existente en el puerto `5000` y no agregar servicios
  nuevos no aprobados.

## Criterios de aceptación

1. `mvn compile` termina correctamente en Windows.
2. La app Swing inicia y muestra su ventana.
3. OpenCV carga sus bibliotecas nativas; la ausencia real de cámara se informa
   como estado de dispositivo, no como fallo de clase.
4. El servidor SuperCollider está disponible en UDP `127.0.0.1:57110` si se ha
   iniciado y evaluado.
5. El proyecto Android puede compilarse o el bloqueo exacto de herramientas queda
   registrado sin inventar éxito.
6. Las pruebas físicas de teléfono, cámara, gamepad y altavoz quedan pendientes
   hasta contar con los dispositivos y el entorno activo.

## Verificaciones

No ejecutar y declarar pruebas físicas. Registrar compilaciones, arranque de
procesos y errores de dependencias por separado.

## Verificación realizada

El 2026-12-01 se verificó en Windows:

- Maven compiló el proyecto Java con las clasificaciones nativas Windows.
- La ventana Swing inició y anunció el servidor móvil en el puerto `5000`.
- OpenCV cargó correctamente y la cámara se informó como conectada.
- SuperCollider inició el servidor local y cargó las cuatro definiciones,
  incluida `pianoSostenido`.
- `BibliotecasNativasTest` terminó con `BUILD SUCCESS`, pero su caso quedó omitido
  según las condiciones del propio test; no se presenta como prueba física.
- No hubo gamepad disponible y no se realizó prueba física con uno.
- Android Studio requiere instalación interactiva/elevada, así que se usaron
  JDK 17, Gradle 8.9 y Android SDK 35. La APK se compiló, instaló y abrió en el
  teléfono conectado por USB; el sonido físico sigue pendiente.
