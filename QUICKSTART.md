📚 **RaspiControl - Documentación Completa**

## 📂 Carpetas del Proyecto

```
RaspiControl/
├── backend/                 # Servidor Flask (Raspberry Pi)
│   ├── app.py              # Aplicación principal
│   ├── config.py           # Configuración GPIO
│   ├── gpio_controller.py  # Controlador GPIO
│   ├── requirements.txt    # Dependencias Python
│   ├── .env.example        # Variables de entorno (ejemplo)
│   ├── install.sh          # Script de instalación
│   └── README.md           # Documentación del backend
│
├── android/                 # Aplicación Android (Kotlin)
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/raspicontrol/app/
│   │   │   │   ├── data/api/        # Networking
│   │   │   │   │   ├── ApiClient.kt
│   │   │   │   │   ├── RaspiApiService.kt
│   │   │   │   │   └── Models.kt
│   │   │   │   ├── ui/              # Interfaz
│   │   │   │   │   ├── MainActivity.kt
│   │   │   │   │   ├── screens/
│   │   │   │   │   │   └── MainScreen.kt
│   │   │   │   │   ├── viewmodel/
│   │   │   │   │   │   └── DeviceViewModel.kt
│   │   │   │   │   └── theme/
│   │   │   │   │       └── Theme.kt
│   │   │   └── res/
│   │   │       ├── values/
│   │   │       │   ├── strings.xml
│   │   │       │   ├── colors.xml
│   │   │       │   └── themes.xml
│   │   │       └── AndroidManifest.xml
│   ├── build.gradle        # Configuración Gradle
│   ├── settings.gradle     # Configuración modelos
│   ├── INSTALLATION.md     # Guía de instalación
│   └── README.md           # Documentación Android
│
├── .github/
│   └── copilot-instructions.md  # Instrucciones para Copilot
│
├── README.md               # Documentación principal
└── QUICKSTART.md          # Esta guía

```

## 🎯 Inicio Rápido

### Backend (Raspberry Pi)

```bash
cd backend
bash install.sh
source venv/bin/activate
sudo python app.py
```

### Android

1. Abre `android/` en Android Studio
2. Espera sincronización de Gradle
3. Settings ⚙️ → Ingresa IP de Raspy
4. Run (Shift+F10)

### Acceso Remoto

```bash
# Terminal en Raspberry Pi
ngrok http 5000
# Copia URL y úsala en la app
```

## 🔌 GPIO Pinout

| Pin  | GPIO | Uso          |
|------|------|--------------|
| 11   | 17   | Salida 1     |
| 13   | 27   | Salida 2     |
| 15   | 22   | Salida 3     |
| 16   | 23   | Salida 4     |
| 18   | 24   | Entrada      |
| 6    | GND  | Tierra       |
| 2    | 5V   | Alimentación |

**Verifica con la documentación de tu placa específica**

## 📱 Funcionalidades de la App

✅ Conectar a servidor Flask  
✅ Controlar 4 salidas (relés)  
✅ Monitorear sensor (rojo/verde)  
✅ Interfaz intuitiva  
✅ Configuración dinámica de URL  

## 🌍 Acceso desde el Extranjero

Si quieres usar la app **desde China** o cualquier país:

1. **Instala ngrok** en la Raspberry Pi
2. **Ejecuta**: `ngrok http 5000`
3. **Copia la URL** generada (ej: https://xyz123.ngrok.io)
4. **En la app**: Settings ⚙️ → Pega URL → Conectar

Ahora podrás controlar tus relés desde cualquier lugar del mundo.

## 🔧 Cambiar Pines GPIO

Para usar diferentes pines:

1. **Backend**: Edita `backend/config.py`
   ```python
   GPIO_OUTPUTS = {
       "relay1": 17,  # Cambiar aquí
       ...
   }
   GPIO_INPUT = 24  # O aquí
   ```
2. **Reinicia** el servidor

## 📡 API REST Completa

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/health` | Estado del servidor |
| GET | `/api/outputs` | Ver todas las salidas |
| GET | `/api/outputs/{nombre}` | Ver salida específica |
| POST | `/api/outputs/{nombre}` | Controlar salida |
| GET | `/api/input` | Leer entrada |
| GET | `/api/all` | Estado completo |

**Body para POST**: `{"state": true}` o `{"state": false}`

## 🐛 Solución de Problemas Comunes

**App no conecta:**
- ¿Servidor Flask corriendo? `sudo python app.py`
- ¿Misma red WiFi?
- ¿IP correcta en Settings?

**GPIO no responde:**
- ¿Ejecutaste con `sudo`?
- ¿Pines configurados correctamente?
- ¿Librería RPi.GPIO instalada?

**Ngrok no funciona:**
- ¿Cuenta creada en ngrok.com?
- ¿Token configurado? `ngrok config add-authtoken <TOKEN>`
- ¿URL https (no http)?

## 📞 Contacto

Para ayuda, revisa los README individuales:
- Backend: `backend/README.md`
- Android: `android/README.md`

---

**¡Tu proyecto IoT está listo! ¡Diviértete! 🎉**
