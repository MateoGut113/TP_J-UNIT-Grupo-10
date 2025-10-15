package entidades;

import org.example.entidades.ConversorTemperatura;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConversorTemperaturaTest {

    @Test
    public void testCeroGradosCelsius() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double resultado = conversor.convertirACelsiusAFahrenheit(0);
        System.out.println("Resultado de 0°C: " + resultado + " °F");
        assertEquals(32.0, resultado, 0.001);
    }

    @Test
    public void testTemperaturaPositiva() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double resultado = conversor.convertirACelsiusAFahrenheit(100);
        System.out.println("Resultado de 100°C: " + resultado + " °F");
        assertEquals(212.0, resultado, 0.001);
    }

    @Test
    public void testTemperaturaNegativa() {
        ConversorTemperatura conversor = new ConversorTemperatura();
        double resultado = conversor.convertirACelsiusAFahrenheit(-40);
        System.out.println("Resultado de -40°C: " + resultado + " °F");
        assertEquals(-40.0, resultado, 0.001);
    }
}

