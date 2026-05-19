# Android App: RaspiControl

## Instalación y Configuración

### Requisitos
- Android Studio (Giraffe 2022.3.1 o superior)
- SDK 33 o superior
- Kotlin 1.7.20+

### Pasos

1. **Abrir el proyecto en Android Studio**
   - Abre Android Studio
   - File → Open → Navega a la carpeta `android/`

2. **Sincronizar Gradle**
   - Android Studio sincronizará automáticamente las dependencias
   - Si no sucede, File → Sync Now

3. **Configurar el emulador o dispositivo**
   - Emulador: Tools → Device Manager → Create Virtual Device
   - O conecta un dispositivo real con USB y depuración activada

4. **Compilar y ejecutar**
   - Run → Run 'app'
   - O presiona Shift + F10

## Configuración de la Conexión

1. En la app, toca el ícono de **Engranaje** (Settings)
2. Ingresa la URL del servidor:
   - **Local**: `http://192.168.1.100:5000` (cambiar IP según tu red)
   - **Remoto (Ngrok)**: `https://abc123.ngrok.io`
3. Toca "Conectar"

## Estructura del Código

```
src/main/java/com/raspicontrol/app/
├── data/api/
│   ├── ApiClient.kt          # Cliente HTTP con Retrofit
│   ├── RaspiApiService.kt    # Interfaz de endpoints
│   └── Models.kt             # Modelos de datos
├── ui/
│   ├── MainActivity.kt       # Actividad principal
│   ├── screens/
│   │   └── MainScreen.kt     # Interfaz principal con Compose
│   ├── viewmodel/
│   │   └── DeviceViewModel.kt # Lógica de negocio
│   └── theme/
│       └── Theme.kt          # Tema de la app
└── res/
    ├── values/
    │   ├── strings.xml       # Textos
    │   ├── colors.xml        # Colores
    │   └── themes.xml        # Estilos
    └── AndroidManifest.xml   # Configuración
```

## Funcionalidades

✅ Conectar a servidor Raspberry Pi  
✅ Controlar 4 salidas (encender/apagar)  
✅ Leer entrada digital (sensor rojo/verde)  
✅ Actualizar estado en tiempo real  
✅ Cambiar URL del servidor dinámicamente  
✅ Indicador de conexión  

## Troubleshooting

### No se conecta al servidor local
- Verifica que la Raspberry Pi está en la misma red WiFi
- Usa `ifconfig` en la Raspy para obtener su IP
- Asegúrate de que el servidor Flask está corriendo

### Conexión rechazada desde dispositivo remoto
- Verifica que ngrok está corriendo
- Copia la URL correcta (https://...)
- Verifica que tu móvil tiene conexión a internet

### Errores de compilación
- Limpia Gradle: File → Invalidate Caches
- Vuelve a sincronizar: File → Sync Now
- Asegúrate de tener Java 11 instalado

## Notas de Desarrollo

- La app usa **Jetpack Compose** para la UI
- **Retrofit** para comunicación HTTP
- **Coroutines** para operaciones asincrónicas
- **ViewModel** para gestión de estado
