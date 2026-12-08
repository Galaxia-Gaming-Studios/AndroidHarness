<div align="center">

<img src=".github/assets/icon.svg" alt="AndroidHarness logo" width="128">

# AndroidHarness

**Un agente de código IA y asistente de chat que funciona en tu teléfono Android.**

Sin PC. Sin root.

<p>
  <a href="https://github.com/Sanuu7/AndroidHarness/releases/latest"><img src=".github/assets/download-from-github.png" alt="Descargar desde GitHub" height="54"></a>
  <a href="https://play.google.com/store/apps/details?id=com.galaxia.androidharness.app"><img src=".github/assets/google-play.png" alt="Disponible en Google Play" height="54"></a>
</p>

[![Licencia: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

</div>

> ⚠️ **Fork experimental** — Este repositorio es un fork experimental de [AndroidHarness](https://github.com/Sanuu7/AndroidHarness). Se realizan cambios visuales y de estilo (tema, formas, colores) sin modificar la lógica interna. No se garantiza estabilidad ni compatibilidad con el proyecto original.

## Acerca de

AndroidHarness es una app nativa de Android, escrita en Kotlin con Jetpack Compose, para trabajar en proyectos de código reales desde tu teléfono. El agente lee y edita archivos, ejecuta comandos en un toolchain Linux real (bash, git, python, node), hace push a GitHub, controla un navegador y muestra cada paso en un chat que puedes inspeccionar.

La app tiene dos secciones:

- **Code** es el agente. Trabaja dentro de una carpeta de proyecto con archivos, shell, git, tests y herramientas de navegador.
- **Chat** es para preguntas cotidianas, investigación, escritura y lluvia de ideas. Usa herramientas de solo lectura y puede pasar el trabajo a Code cuando una conversación se convierte en proyecto.

Puedes empezar gratis con el proveedor integrado, que no requiere cuenta, o ejecutar modelos completamente offline en el dispositivo.

## Características principales

- **Agente de código real.** Edición de archivos, shell, git, tests, control de navegador y subagentes. Cada llamada a herramienta genera una tarjeta que puedes abrir para ver exactamente qué pasó.
- **Asistente en todas partes.** Convierte AndroidHarness en el asistente digital de tu teléfono y pregunta sobre cualquier pantalla sin salir de la app en la que estás.
- **Un shell real.** Los comandos se ejecutan a través de Shizuku, emparejamiento Wireless ADB, root opcional, un toolchain Linux basado en Termux, o fallback toybox.
- **Gratis para empezar.** El proveedor integrado sin clave funciona sin registro, y los modelos GGUF locales funcionan offline.
- **Muchos proveedores.** Anthropic, Google Gemini, cuentas de ChatGPT, cualquier endpoint compatible con OpenAI y cadenas de fallback.
- **21 idiomas.** Cambia el idioma de la app en cualquier momento sin reiniciar.

## Cómo empezar

1. Instala la app desde [Google Play](https://play.google.com/store/apps/details?id=com.galaxia.androidharness.app) o [GitHub Releases](https://github.com/Sanuu7/AndroidHarness/releases/latest), o compílala desde el código fuente.
2. Otorga acceso a archivos si lo deseas. El acceso a todos los archivos permite que el shell y las herramientas de archivo usen rutas reales.
3. Elige un modelo. Usa el proveedor integrado sin clave, agrega una API key en Configuración, o descarga un modelo en Configuración → Modelos locales.
4. Recomendado: instala [Shizuku](https://github.com/RikkaApps/Shizuku), empareja Wireless ADB en Configuración → Terminal y dispositivo, o instala el entorno Linux desde dentro de la app.

Luego abre un espacio de trabajo y pide un cambio, o abre Chat para cualquier cosa que no necesite un proyecto.

## Compilar desde el código fuente

Necesitas JDK 17 y el Android SDK.

```bash
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Ejecutar las pruebas unitarias:

```bash
./gradlew :app:testDebugUnitTest
```

## Contribuir

Reportes de bugs, correcciones, tests y documentación son bienvenidos. Consulta [CONTRIBUTING.md](CONTRIBUTING.md) para la configuración completa.

## Licencia

Publicado bajo la [Licencia MIT](LICENSE).
