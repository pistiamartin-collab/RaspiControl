#!/bin/bash

# Guía de instalación del Backend en Raspberry Pi

echo "🚀 Instalando RaspiControl Backend..."

# Cambiar a la carpeta backend
cd backend

# Crear entorno virtual
echo "📦 Creando entorno virtual..."
python3 -m venv venv

# Activar entorno
echo "⚡ Activando entorno..."
source venv/bin/activate

# Instalar dependencias
echo "📥 Instalando dependencias..."
pip install -r requirements.txt

# Crear archivo .env si no existe
if [ ! -f .env ]; then
    echo "🔧 Creando archivo .env..."
    cp .env.example .env
fi

echo ""
echo "✅ Instalación completada!"
echo ""
echo "Para ejecutar el servidor:"
echo "  1. source venv/bin/activate"
echo "  2. sudo python app.py"
echo ""
echo "Para acceso remoto (ngrok):"
echo "  ngrok http 5000"
