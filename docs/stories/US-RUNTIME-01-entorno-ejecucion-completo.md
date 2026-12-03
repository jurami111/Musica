# US-RUNTIME-01: Entorno y ejecución completa

- **Estado de implementación:** Implementada parcialmente; Android Studio requiere instalación interactiva/elevada y hardware pendiente
- **Estado de revisión:** Approved
- **Aprobado por:** Usuario que solicitó la implementación, 2026-12-01
- **Revisión del profesor:** Pendiente
- **Spec relacionada:** [SPEC-RUNTIME-01](../specs/17-entorno-ejecucion-completo.md)

## Objetivo y alcance

Preparar el proyecto Power Band para ejecutar todos los componentes disponibles en
este equipo: compilación Java, interfaz Swing, dependencias nativas de Windows,
servidor SuperCollider y herramientas Android necesarias para compilar la app móvil.

No se puede afirmar que la cámara, el gamepad, el teléfono, el audio o SuperCollider
funcionen físicamente hasta que exista una validación con el hardware correspondiente.

## Criterios de aceptación

1. El proyecto Java se compila y genera un classpath ejecutable en Windows.
2. Las dependencias nativas de OpenCV/OpenBLAS incluyen y cargan los binarios
   compatibles con Windows.
3. SuperCollider puede iniciarse localmente y el bloque de synths puede evaluarse.
4. Android Studio o las herramientas Gradle/SDK pueden compilar `android-instrument`.
5. La aplicación Swing inicia sin exigir el hardware para arrancar.
6. Las comprobaciones se dejan documentadas por separado de las pruebas físicas.

## Resultado y verificaciones

- Maven 3.9.11 se instaló en `C:\Tools\apache-maven`.
- Se añadieron las dependencias nativas Windows de OpenCV, JavaCPP y OpenBLAS.
- `mvn -B clean compile dependency:build-classpath ...` terminó con
  `BUILD SUCCESS` el 2026-12-01.
- La ventana Swing inició y el servidor móvil abrió el puerto `5000`.
- La cámara quedó conectada tras cargar las bibliotecas nativas de Windows.
- SuperCollider 3.14.1 se inició, abrió el servidor en `127.0.0.1:57110` y
  cargó `classicPiano`, `pianoSostenido`, `stringBass` y `organ70s`.
- `BibliotecasNativasTest` compiló y terminó con `BUILD SUCCESS`; su único caso
  quedó omitido por el propio test en este entorno.
- No se detectó un gamepad compatible.
- Android Studio no fue necesario para la compilación final: se configuraron
  JDK 17, Gradle 8.9 y el SDK Android 35 por línea de comandos.
- `android-instrument:assembleDebug` terminó con `BUILD SUCCESSFUL` el
  2026-12-01 y produjo `app-debug.apk`.
- El teléfono se conectó por USB; la APK Android se instaló y se abrió.
  La validación física del sonido sigue pendiente.
