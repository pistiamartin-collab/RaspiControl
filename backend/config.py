import os
from dotenv import load_dotenv

load_dotenv()

# GPIO Pin Configuration

GPIO_OUTPUTS = {
    "relay1": 17,
    "relay2": 27,
    "relay3": 22,
    "relay4": 23,
    "relay5": 18,
    "relay6": 15,
    "relay7": 4,
    "relay8": 14,
}



GPIO_INPUTS = {
    "in1": 25,
    "in2": 9,
    "in3": 10,
    "in4": 24,
}


# Flask Configuration
DEBUG = os.getenv("DEBUG", "False") == "True"
PORT = int(os.getenv("PORT", 5000))
HOST = os.getenv("HOST", "0.0.0.0")

# Ngrok tunnel configuration
NGROK_TUNNEL = os.getenv("NGROK_TUNNEL", None)
