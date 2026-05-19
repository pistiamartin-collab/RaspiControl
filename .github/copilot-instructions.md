- [x] Clarify Project Requirements
	✅ IoT Control App: Raspberry Pi backend + Android frontend

- [x] Scaffold the Project
	✅ Backend: Flask API con control GPIO
	✅ Android: Jetpack Compose UI moderna

- [x] Customize the Project
	✅ Control de 4 salidas + 1 entrada
	✅ Conexión WiFi local y remota (ngrok)
	✅ API RESTful completa
	✅ UI responsiva con Compose

- [x] Ensure Documentation is Complete
	✅ README principal con setup
	✅ Backend README con instalación
	✅ Android README con configuración
	✅ Endpoints API documentados
	✅ Pines GPIO definidos

## Próximos Pasos

1. **Backend (Raspberry Pi)**
   - Instala dependencias: `pip install -r backend/requirements.txt`
   - Ejecuta: `sudo python backend/app.py`

2. **App Android**
   - Abre en Android Studio
   - Actualiza IP en Settings
   - Compila y ejecuta

3. **Acceso Remoto (opcional)**
   - Instala ngrok
   - Ejecuta: `ngrok http 5000`
   - Usa URL en la app

## Configuración de Cableado

Los pines están listos en `backend/config.py`:
- GPIO 17, 27, 22, 23 → Salidas (Relés)
- GPIO 24 → Entrada (Sensor)

Cáblealos según tu placa específica.

---

✅ **Proyecto completamente scaffolded y listo para usar**
