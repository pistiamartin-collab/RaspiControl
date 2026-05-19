try:
    import RPi.GPIO as GPIO
except ImportError:
    GPIO = None
    print("⚠️ RPi.GPIO no disponible. Usando mock.")

from config import GPIO_OUTPUTS, GPIO_INPUT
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
                GPIO.output(pin, GPIO.LOW)
            
            # Configurar entrada
            GPIO.setup(GPIO_INPUT, GPIO.IN, pull_up_down=GPIO.PUD_DOWN)
        else:
            print("Mock mode: GPIO deshabilitado")
        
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
    
    def read_input(self):
        """Lee el estado de la entrada"""
        if GPIO:
            return GPIO.input(GPIO_INPUT) == GPIO.HIGH
        return False
    
    def cleanup(self):
        """Limpia los GPIO"""
        if GPIO:
            GPIO.cleanup()