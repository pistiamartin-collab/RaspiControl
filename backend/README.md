# Backend: API Flask para Raspberry Pi

## Instalación

### 1. Crear entorno virtual
```bash
cd backend
python3 -m venv venv
source venv/bin/activate  # Linux/Mac
# o en Windows:
# venv\Scripts\activate
```

### 2. Instalar dependencias
```bash
pip install -r requirements.txt
```

### 3. Configurar variables de entorno
```bash
cp .env.example .env
# Editar .env si es necesario
```

### 4. Ejecutar el servidor
```bash
python app.py
```

El servidor estará disponible en: `http://localhost:5000`

### 5. Configurar autoinicio con systemd (Raspberry Pi)
1. Copia `raspi-control.service.example` a `raspi-control.service`.
2. Edita las rutas dentro de `raspi-control.service` para que apunten a tu carpeta real y al intérprete de Python del entorno virtual.
3. Copia el servicio y habilítalo:
```bash
sudo cp raspi-control.service /etc/systemd/system/raspi-control.service
sudo systemctl daemon-reload
sudo systemctl enable raspi-control.service
sudo systemctl start raspi-control.service
```
4. Verifica el estado:
```bash
sudo systemctl status raspi-control.service
```

## Endpoints de la API

### Health Check
- **GET** `/api/health` - Verifica que el servidor esté activo

### Salidas (Relés)
- **GET** `/api/outputs` - Obtiene estado de todas las salidas
- **GET** `/api/outputs/<relay_name>` - Obtiene estado de una salida
- **POST** `/api/outputs/<relay_name>` - Controla una salida

  Body: `{"state": true}` o `{"state": false}`

### Entrada (Sensor)
- **GET** `/api/input` - Lee el estado del sensor

### Estado Completo
- **GET** `/api/all` - Obtiene todo (salidas + entrada)

## Configuración de Pines GPIO

| Componente | Pin GPIO | Propósito |
|-----------|----------|-----------|
| Relay 1   | GPIO 17  | Salida 1  |
| Relay 2   | GPIO 27  | Salida 2  |
| Relay 3   | GPIO 22  | Salida 3  |
| Relay 4   | GPIO 23  | Salida 4  |
| Sensor    | GPIO 24  | Entrada   |

## Acceso Remoto con Ngrok

### Instalación de Ngrok
```bash
# Descarga desde https://ngrok.com/download
# o con apt (en Linux)
sudo apt install ngrok
```

### Usar Ngrok
```bash
# En otra terminal, exponer el servidor
ngrok http 5000

# Copia la URL pública (ej: https://abc123.ngrok.io)
# Usa esa URL en la app Android
```

## Pruebas con cURL

```bash
# Health check
curl http://localhost:5000/api/health

# Obtener todas las salidas
curl http://localhost:5000/api/outputs

# Encender relay1
curl -X POST http://localhost:5000/api/outputs/relay1 \
  -H "Content-Type: application/json" \
  -d '{"state": true}'

# Leer sensor
curl http://localhost:5000/api/input
```

## Notas Importantes

- ⚠️ Este código requiere **librería RPi.GPIO**, solo funciona en Raspberry Pi
- Requiere permisos de administrador: `sudo python app.py`
- Los GPIO se limpian automáticamente al cerrar la app
