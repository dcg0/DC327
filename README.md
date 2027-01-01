
<p align="center">
  <a href="https://github.com/dcg0/DC327/actions/workflows/android.yml"><img src="https://github.com/dcg0/DC327/actions/workflows/android.yml/badge.svg" alt="Android CI"></a>
  <a href="https://github.com/dcg0/DC327/actions/workflows/security.yml"><img src="https://github.com/dcg0/DC327/actions/workflows/security.yml/badge.svg" alt="Security checks"></a>
  <a href="https://github.com/dcg0/DC327/security"><img src="https://img.shields.io/badge/security-policy%20available-brightgreen?logo=github" alt="Security policy available"></a>
</p>

<div align="center">

![DC-ELM327](logonoche.png)

# 🔌 DC-ELM327
### Diagnóstico Automotriz OBD-II — En tu celular

![Portada](portadanoche.png)

> 🚗 Sensores en tiempo real • 📊 Gráficas dinámicas  
> 🔧 Lectura y borrado de códigos de falla  
> 📄 Exportación CSV • 📡 Bluetooth / BLE / USB / Wi-Fi

---

## ⬇️ Descargar APK — Última Versión

### 📥 DC327 v2.7.10 (entrega propia)
**[⬇️ DC327-v2.7.10-debug.apk](https://github.com/dcg0/DC327/releases/download/v2.7.10/DC327-v2.7.10-debug.apk)**

- 📦 Tamaño: 7.944.224 bytes
- 📱 Android 4.2 (API 17) o superior
- ✅ Firmada para pruebas (clave de depuración, Android CI desde `main`)
- 🔗 [Release v2.7.10](https://github.com/dcg0/DC327/releases/tag/v2.7.10)
- SHA-256: `3758e2b7d66d74110d14d758cacc65cc6a86a2718032c25bc904875e7d8b2b6f`

### 📥 v2.7.10-debug
**[⬇️ DC-ELM327-debug.apk](https://github.com/dcg0/DC-ELM327/releases/download/v2.7.10-debug/DC-ELM327-debug.apk)**

- 📦 Tamaño: 6.541.846 bytes
- 📱 Android 4.2 (API 17) o superior
- ✅ Firmada para pruebas
- 🔗 [Ver en Publicaciones / Releases](https://github.com/dcg0/DC-ELM327/releases/latest)

> ⚠️ Esta versión está firmada con clave de depuración. Para producción o Google Play, genera tu propia firma de lanzamiento.

</div>

---

## 📋 ¿Qué es DC-ELM327?

**DC-ELM327** es una aplicación Android que convierte tu celular en un escáner automotriz completo. Al conectar un adaptador **ELM327** al puerto OBD de tu vehículo, obtienes todos los datos de la computadora del auto en tiempo real.

> ✅ Incluye **Modo Demo** — prueba todo sin necesidad de tener el adaptador o el auto conectado.

---

## ✅ Características

- ✅ Conexión por **Bluetooth clásico, BLE, USB y Wi-Fi/red**
- ✅ Lectura y borrado de códigos de avería (DTC) con descripción
- ✅ Datos en vivo, selección de PIDs y gráficas dinámicas
- ✅ Vista de tablero, HUD y dashboard WebView
- ✅ Información del vehículo, freeze frames y pruebas de control
- ✅ Guardar/cargar mediciones y **exportar a CSV**
- ✅ Modo Demo completo
- ✅ Configuración de unidades, modo día/noche, pantalla completa
- ✅ Soporte para plugins
- ✅ Interfaz en varios idiomas

> 💡 La comunicación real depende de un adaptador ELM327 compatible y los permisos de Bluetooth/USB/red del dispositivo.

---

## 📱 Requisitos

- Android 4.2 (API 17) o superior
- Adaptador ELM327 compatible (Bluetooth recomendado)
- Permiso de Dispositivos cercanos en Android 12+; permiso de Ubicación para escanear en Android 6–11

## 🔧 Instalación

1. Descarga `DC-ELM327-debug.apk` desde el enlace de arriba
2. Permite **instalar aplicaciones de fuentes desconocidas**
3. Abre la app → elige tu tipo de conexión
4. Empareja tu módulo ELM327 por Bluetooth → **Conectar** ✅
5. Sin auto → selecciona **Modo Demo** para probar todo

---

## 🛠️ Para desarrolladores — Compilar desde el código

### Requisitos
- **JDK 17** (incluye `javac`)
- **Android SDK Platform 36** + Build Tools 36.0.0
- Gradle Wrapper incluido

### Comandos
```bash
chmod +x gradlew
./gradlew clean test assembleDebug
```

---

## 🌙 Galería nocturna y descargas

![Portada nocturna DC-ELM327](portadanoche.png)

La portada nocturna representa la versión principal de **DC-ELM327** y se utiliza también como referencia visual del proyecto.

### 1. DC-ELM327 Debug v2.7.10

![DC-ELM327 Debug](portadanoche.png)

- **Descarga directa:** [DC-ELM327-debug.apk](https://github.com/dcg0/DC-ELM327/releases/download/v2.7.10-debug/DC-ELM327-debug.apk)
- **Release:** [v2.7.10-debug](https://github.com/dcg0/DC-ELM327/releases/tag/v2.7.10-debug)
- **Repositorio:** [dcg0/DC-ELM327](https://github.com/dcg0/DC-ELM327)

### 2. DC-ELM327 HC v0.1.0

![DC-ELM327 HC](portadanoche.png)

- **Descarga directa:** [app-release.apk](https://github.com/dcg0/DC-elm327HC/releases/download/v0.1.0/app-release.apk)
- **Release:** [v0.1.0](https://github.com/dcg0/DC-elm327HC/releases/tag/v0.1.0)
- **Repositorio:** [dcg0/DC-elm327HC](https://github.com/dcg0/DC-elm327HC)

### 3. DCecuelm327 Debug build-1

![DCecuelm327 Debug](logonoche.png)

- **Descarga directa:** [androbd-debug.apk](https://github.com/dcg0/DCecuelm327/releases/download/build-1/androbd-debug.apk)
- **Release:** [build-1](https://github.com/dcg0/DCecuelm327/releases/tag/build-1)
- **Repositorio:** [dcg0/DCecuelm327](https://github.com/dcg0/DCecuelm327)

## 📊 Tabla rápida de descargas

| # | Proyecto | APK | Enlace |
|---:|---|---|---|
| 0 | DC327 v2.7.10 (propio) | `DC327-v2.7.10-debug.apk` | [Descargar](https://github.com/dcg0/DC327/releases/download/v2.7.10/DC327-v2.7.10-debug.apk) |
| 1 | DC-ELM327 Debug | `DC-ELM327-debug.apk` | [Descargar](https://github.com/dcg0/DC-ELM327/releases/download/v2.7.10-debug/DC-ELM327-debug.apk) |
| 2 | DC-ELM327 HC | `app-release.apk` | [Descargar](https://github.com/dcg0/DC-elm327HC/releases/download/v0.1.0/app-release.apk) |
| 3 | DCecuelm327 Debug | `androbd-debug.apk` | [Descargar](https://github.com/dcg0/DCecuelm327/releases/download/build-1/androbd-debug.apk) |

## 🔗 Enlaces principales

- [Repositorio público DC327](https://github.com/dcg0/DC327)
- [Página web DC-carECU](https://dcg0.github.io/DC-carECU/)
- [Repositorio DC-carECU](https://github.com/dcg0/DC-carECU)
> **Nota:** el `.gitignore` de este repositorio sigue el estándar universal de DC-LAB, adaptado a este proyecto conservando sus reglas específicas.
