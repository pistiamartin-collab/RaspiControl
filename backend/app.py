from flask import Flask, jsonify, request
from flask_cors import CORS
from gpio_controller import GPIOController
from config import DEBUG, PORT, HOST, NGROK_TUNNEL
import atexit

app = Flask(__name__)
CORS(app)

# Inicializar controlador GPIO
gpio = GPIOController()

# Limpiar GPIO solo al salir de la aplicación
atexit.register(lambda: (gpio.cleanup(), print("🛑 GPIO limpiado, servidor cerrado")))

# ============ ROUTES ============

@app.route("/api/health", methods=["GET"])
def health():
    """Verifica que el servidor esté funcionando"""
    return jsonify({"status": "ok", "message": "Servidor activo"})

@app.route("/api/outputs", methods=["GET"])
def get_outputs():
    """Obtiene el estado de todas las salidas"""
    return jsonify({"outputs": gpio.get_all_outputs()})

@app.route("/api/outputs/<relay_name>", methods=["GET"])
def get_output(relay_name):
    """Obtiene el estado de una salida específica"""
    try:
        state = gpio.get_output_state(relay_name)
        return jsonify({"relay": relay_name, "state": state})
    except ValueError as e:
        return jsonify({"error": str(e)}), 400

@app.route("/api/outputs/<relay_name>", methods=["POST"])
def set_output(relay_name):
    """Controla una salida"""
    try:
        data = request.get_json()
        state = data.get("state")
        
        if state is None:
            return jsonify({"error": "Campo 'state' requerido"}), 400
        
        result = gpio.set_output(relay_name, state)
        return jsonify(result)
    except ValueError as e:
        return jsonify({"error": str(e)}), 400

@app.route("/api/input", methods=["GET"])
def read_input():
    """Lee el estado de la entrada (sensor)"""
    try:
        value = gpio.read_input()
        return jsonify({"input": "pin24", "value": value})
    except Exception as e:
        return jsonify({"error": str(e)}), 500

@app.route("/api/all", methods=["GET"])
def get_all_status():
    """Obtiene el estado completo del sistema"""
    try:
        return jsonify({
            "outputs": gpio.get_all_outputs(),
            "input": gpio.read_input()
        })
    except Exception as e:
        return jsonify({"error": str(e)}), 500

# ============ ERROR HANDLERS ============

@app.errorhandler(404)
def not_found(error):
    return jsonify({"error": "Endpoint no encontrado"}), 404

@app.errorhandler(500)
def internal_error(error):
    return jsonify({"error": "Error interno del servidor"}), 500

# ============ STARTUP ============

if __name__ == "__main__":
    print(f"🔌 GPIO Outputs: {list(gpio.state.keys())}")
    print(f"📥 GPIO Input: PIN 24")
    print(f"🌐 Servidor en {HOST}:{PORT}")
    print("🚀 Servidor iniciado")
    if NGROK_TUNNEL:
        print(f"📡 Ngrok tunnel: {NGROK_TUNNEL}")
    app.run(host=HOST, port=PORT, debug=DEBUG)
