#!/bin/bash

# Este script copia el servicio de systemd a /etc/systemd/system y lo habilita.
# Edita la ruta en raspi-control.service.example antes de ejecutar.

SERVICE_FILE="raspi-control.service"
TARGET_DIR="/etc/systemd/system"

if [ "$EUID" -ne 0 ]; then
    echo "Por favor ejecuta este script como root: sudo bash $0"
    exit 1
fi

if [ ! -f "$SERVICE_FILE" ]; then
    echo "No se encontró $SERVICE_FILE en $(pwd)"
    echo "Asegúrate de crear el servicio basado en raspi-control.service.example"
    exit 1
fi

cp "$SERVICE_FILE" "$TARGET_DIR/"
chmod 644 "$TARGET_DIR/$SERVICE_FILE"
systemctl daemon-reload
systemctl enable "$SERVICE_FILE"
systemctl start "$SERVICE_FILE"

echo "Servicio instalado y arrancado."
