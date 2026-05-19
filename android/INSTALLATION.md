# RaspiControl Android App

## Guía de Instalación Rápida

### Requisitos
- Android Studio 2022.3.1 (Giraffe) o superior
- SDK 33 compileSdk
- Java 11

### Pasos

1. **Abre Android Studio**
2. **File → Open → Selecciona la carpeta `android/`**
3. **Espera a que se sincronicen las dependencias** (gradle)
4. **Conecta tu dispositivo** Android o inicia un emulador
5. **Run → Run 'app'** (o Shift+F10)

## Configuración de Conexión

En la app:
1. Toca ⚙️ (Settings)
2. Ingresa URL: `http://TU_IP_RASPY:5000`
3. Toca "Conectar"

Para obtener la IP de la Raspy:
```bash
# En la Raspberry Pi
ifconfig | grep inet
```

## Estructura de la App

```
src/main/java/com/raspicontrol/app/
├── data/api/
│   ├── ApiClient.kt        # Cliente Retrofit
│   ├── RaspiApiService.kt  # Interfaz API
│   └── Models.kt           # DTOs
├── ui/
│   ├── MainActivity.kt      # Punto de entrada
│   ├── screens/
│   │   └── MainScreen.kt    # UI principal
│   ├── viewmodel/
│   │   └── DeviceViewModel.kt # Lógica
│   └── theme/
│       └── Theme.kt         # Tema
└── res/
    └── values/
        ├── strings.xml
        ├── colors.xml
        └── themes.xml
```

## Componentes Principales

### 🎛️ UI (Jetpack Compose)
- **RelayButton**: Botones para encender/apagar salidas
- **SensorIndicator**: Círculo que muestra estado del sensor
- **ConnectionStatus**: Indicador de conexión
- **SettingsDialog**: Configuración de URL

### 🔗 Networking (Retrofit)
- **ApiClient**: Maneja la conexión HTTP
- **RaspiApiService**: Define endpoints
- **Models**: Respuestas JSON

### ⚙️ ViewModel
- **DeviceViewModel**: Gestiona estado y comunica con API
- **DeviceState**: Estado de relés y sensor

## Uso

### Controlar una salida
```kotlin
viewModel.toggleRelay("relay1")  // Alterna relay1
```

### Leer sensor
```kotlin
viewModel.readSensor()  // Lee entrada
```

### Actualizar todo
```kotlin
viewModel.pollStatus()  // Actualiza estado
```

## Troubleshooting

### ❌ "Unable to resolve symbol"
- File → Invalidate Caches → Invalidate and Restart
- File → Sync Now

### ❌ No conecta al servidor
- Verifica que Flask está corriendo en la Raspy
- Ping a la IP desde tu móvil
- URL correcta: `http://192.168.x.x:5000` (sin https local)

### ❌ Errores de compilación
- Limpia el build: Build → Clean Project
- Sincroniza gradle: File → Sync Now
- Verifica Java 11: File → Project Structure

## Notas Importantes

- 🔒 Cleartext traffic (http) permitido solo para debugging (AndroidManifest.xml)
- 📡 Coroutines para operaciones de red asincrónicas
- 🎨 Material 3 Design System
- 🏗️ MVVM con ViewModel + StateFlow

---

**¿Problemas?** Abre Android Studio Logcat y busca errores.
