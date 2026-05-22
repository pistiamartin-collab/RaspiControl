try:
    import RPi.GPIO as GPIO
except ImportError:
    GPIO = None
    print("⚠️ RPi.GPIO no disponible. Usando mock.")

from config import GPIO_OUTPUTS, GPIO_INPUTS
import time


class GPIOController:

    def __init__(self):
        """Inicializa el controlador GPIO"""
        if GPIO:
            GPIO.setmode(GPIO.BCM)
            GPIO.setwarnings(False)

            # Configurar salidas
            for relay_name, pin in GPIO_OUTPUTS.items():
                GPIO.setup(pin, GPIO.OUT)
                GPIO.output(pin, GPIO.LOW)  # ACTIVE HIGH → LOW = OFF

            # ✅ NUEVO: Configurar múltiples entradas
            for input_name, pin in GPIO_INPUTS.items():
                GPIO.setup(pin, GPIO.IN, pull_up_down=GPIO.PUD_DOWN)

        else:
            print("Mock mode: GPIO deshabilitado")

        # Estado interno de salidas
        self.state = {name: False for name in GPIO_OUTPUTS.keys()}

    def set_output(self, relay_name, state):
        """Establece el estado de una salida"""
        if relay_name not in GPIO_OUTPUTS:
            raise ValueError(f"Relay '{relay_name}' no existe")

        if GPIO:
            pin = GPIO_OUTPUTS[relay_name]
            gpio_state = GPIO.HIGH if state else GPIO.LOW
            GPIO.output(pin, gpio_state)

        self.state[relay_name] = state

        return {"relay": relay_name, "state": state}

    def get_output_state(self, relay_name):
        """Obtiene el estado de una salida"""
        if relay_name not in GPIO_OUTPUTS:
            raise ValueError(f"Relay '{relay_name}' no existe")

        return self.state[relay_name]

    def get_all_outputs(self):
        """Obtiene el estado de todas las salidas"""
        return self.state

    # ✅ NUEVO: múltiples entradas
    def read_inputs(self):
        """Lee el estado de todas las entradas"""
        data = {}

        if GPIO:
            for name, pin in GPIO_INPUTS.items():
                data[name] = GPIO.input(pin) == GPIO.HIGH

        return data

    # ✅ Mantenemos compatibilidad con la API vieja
    def read_input(self):
        """Compatibilidad: devuelve solo in1"""
        inputs = self.read_inputs()
        return inputs.get("in1", False)

    def cleanup(self):
        """Limpia los GPIO"""
        if GPIO:
            GPIO.cleanup()