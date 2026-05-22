# 🚀 RaspiControl - IoT Control desde Android

Control tu **Raspberry Pi** desde una app Android. Enciende/apaga 4 salidas (relés) y monitorea una entrada digital. Accede desde cualquier lugar del mundo (hasta desde China) usando WiFi.

## 📋 Requisitos

### Hardware
- Raspberry Pi 3B+ (u otra compatible)
- Placa con 4 salidas y 1 entrada (relés, GPIO)
- Cables de conexión
- Fuente de alimentación

### Software
- **Backend**: Python 3.7+ en Raspberry Pi
- **App**: Android 8+ (API 26+)

## 🎯 Características

✅ **Control remoto** de 4 salidas digitales  
✅ **Monitoreo** de sensor de entrada (rojo/verde)  
✅ **Acceso local** vía WiFi  
✅ **Acceso remoto** con ngrok (gratis)  
✅ **Interface moderna** con Jetpack Compose  
✅ **API RESTful** con Flask  

## 🏗️ Estructura del Proyecto

```
RaspiControl/
├── backend/           # API Flask (Raspberry Pi)
│   ├── app.py         # Servidor principal
│   ├── config.py      # Configuración GPIO
│   ├── gpio_controller.py
│   ├── requirements.txt
│   └── README.md
├── android/           # App Android (Kotlin + Jetpack Compose)
│   ├── src/
│   ├── build.gradle
│   ├── AndroidManifest.xml
│   └── README.md
├── .github/
│   └── copilot-instructions.md
└── README.md
```

## 🔧 Configuración Rápida

### 1️⃣ Backend (Raspberry Pi)

```bash
cd backend
python3 -m venv venv
source venv/bin/activate
pip install -r requirements.txt
sudo python app.py
```

### 2️⃣ App Android

- Abre `android/` en Android Studio
- Actualiza la IP en Settings (ej: 192.168.1.100)
- Presiona Run

### 3️⃣ Acceso Remoto (Opcional)

En otra terminal en la Raspy:

```bash
ngrok http 5000
```

Copia la URL generada y úsala en la app desde cualquier lugar.

## 📍 Pines GPIO Utilizados

| Componente | GPIO | Uso     |
Relay 1 → GPIO 17
Relay 2 → GPIO 27
Relay 3 → GPIO 22
Relay 4 → GPIO 23
Relay 5 → GPIO 18
Relay 6 → GPIO 15 poner pulldown 10K
Relay 7 → GPIO 4
Relay 8 → GPIO 14 poner pulldown 10K
IN1 → GPIO 25 poner pulldown 10K
IN2 → GPIO 10 poner pulldown 10K
IN3 → GPIO 9 poner pulldown 10K
IN4 → GPIO 24 poner pulldown 10K


## 🔌 Cableado

### Conexión de la Placa a Raspberry Pi

```
Placa (4 Salidas + 1 Entrada) → Raspberry Pi GPIO
├── OUT1 → GPIO 17
├── OUT2 → GPIO 27
├── OUT3 → GPIO 22
├── OUT4 → GPIO 23
├── IN1  → GPIO 24
├── GND  → GND
└── VCC  → 5V
```

> ⚠️ Verifica la documentación de tu placa específica

## 📡 Endpoints de la API

### Health Check
```
GET /api/health
```

### Control de Salidas
```
GET    /api/outputs              # Ver todas
GET    /api/outputs/relay1       # Ver una
POST   /api/outputs/relay1       # Controlar
  Body: {"state": true/false}
```

### Lectura de Entrada
```
GET /api/input                   # Leer sensor
GET /api/all                     # Estado completo
```

## 🌍 Acceso Remoto con Ngrok

1. **Instala ngrok**: [ngrok.com](https://ngrok.com/download)
2. **Registra una cuenta** (gratuita)
3. **Inicia el túnel**:
   ```bash
   ngrok http 5000
   ```
4. **Copia la URL** (ej: `https://abc123.ngrok.io`)
5. **Úsala en la app** desde cualquier lugar

## 📱 Uso de la App

1. **Settings** (⚙️) → Ingresa la URL del servidor
2. **Conectar** → La app se conecta y carga el estado
3. **Botones** → Toca para encender/apagar relés
4. **Sensor** → Círculo rojo/verde indica estado

## 🐛 Troubleshooting

### No conecta localmente
- Verifica IP con `ifconfig` en la Raspy
- Ping: `ping 192.168.1.100` desde tu móvil
- Servidor corriendo: `sudo python app.py`

### Conexión rechazada (remota)
- Verifica ngrok está corriendo
- Copia URL correcta (https://...)
- Comprueba datos móvil/WiFi

### Errores de GPIO
- Requiere `sudo`
- Verifica pines configurados en `config.py`
- Instala RPi.GPIO: `pip install RPi.GPIO`

## 📚 Documentación Detallada

- **Backend**: Ver [backend/README.md](backend/README.md)
- **App Android**: Ver [android/README.md](android/README.md)

## 🤝 Contribuir

Mejoras y sugerencias son bienvenidas.

## 📄 Licencia

MIT License - Libre para usar y modificar

---

**¡Disfruta controlando tu Raspy desde cualquier lugar del mundo!** 🌎
