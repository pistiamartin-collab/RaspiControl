import os
from dotenv import load_dotenv

load_dotenv()

# GPIO Pin Configuration
GPIO_OUTPUTS = {
    "relay1": 17,  # Salida 1
    "relay2": 27,  # Salida 2
    "relay3": 22,  # Salida 3
    "relay4": 23,  # Salida 4
}

GPIO_INPUT = 24  # Entrada (sensor)

# Flask Configuration
DEBUG = os.getenv("DEBUG", "False") == "True"
PORT = int(os.getenv("PORT", 5000))
HOST = os.getenv("HOST", "0.0.0.0")

# Ngrok tunnel configuration
NGROK_TUNNEL = os.getenv("NGROK_TUNNEL", None)
