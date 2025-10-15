package org.example.entidades;

public class ConversorTemperatura {
         /**
         * Convierte grados Celsius a Fahrenheit.
         * Fórmula: F = (C × 9/5) + 32
         *
         * @param celsius temperatura en grados Celsius
         * @return temperatura convertida a Fahrenheit
         */
        public double convertirACelsiusAFahrenheit(double celsius) {
            double fahrenheit = (celsius * 9 / 5) + 32;
            System.out.println(celsius + " °C = " + fahrenheit + " °F");
            return fahrenheit;
        }
}
