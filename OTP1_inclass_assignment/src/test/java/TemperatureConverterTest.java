import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureConverterTest {

    private TemperatureConverter temperatureConverter;

    @BeforeEach
    void setup() {
        temperatureConverter = new TemperatureConverter();
    }

    @Test
    void fahrenheitToCelsius() {
        assertEquals(-17.77, temperatureConverter.fahrenheitToCelsius(0), 0.1);
        assertEquals(0, temperatureConverter.fahrenheitToCelsius(32), 0.1);
        assertEquals(53, temperatureConverter.fahrenheitToCelsius(127.4), 0.1);
    }

    @Test
    void celsiusToFahrenheit() {
        assertEquals(127.4, temperatureConverter.celsiusToFahrenheit(53), 0.1);
        assertEquals(32, temperatureConverter.celsiusToFahrenheit(0), 0.1);
        assertEquals(0, temperatureConverter.celsiusToFahrenheit(-17.77), 0.1);
    }

    @Test
    void isExtremeTemperature() {
        assertTrue(temperatureConverter.isExtremeTemperature(-40.99));
        assertFalse(temperatureConverter.isExtremeTemperature(-40));
        assertFalse(temperatureConverter.isExtremeTemperature(12));
        assertTrue(temperatureConverter.isExtremeTemperature(60));
        assertFalse(temperatureConverter.isExtremeTemperature(50));
    }
}