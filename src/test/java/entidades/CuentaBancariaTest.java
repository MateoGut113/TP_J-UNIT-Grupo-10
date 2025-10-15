package entidades;

import org.example.entidades.Cliente;
import org.example.entidades.CuentaBancaria;
import org.example.entidades.CuentaBancariaException;
import org.junit.jupiter.api.*;

public class CuentaBancariaTest {

    Cliente clienteTest = new Cliente("testNro", "testNombre", "testApelllido", 123456);

    CuentaBancaria cuentaBancaria = clienteTest.getCuentaBancaria();

    @Test
    public void depositarDineroTest() {
        cuentaBancaria.depositarDinero(20000.00);
        Assertions.assertEquals(20000.00, cuentaBancaria.getDineroDepositado());

        cuentaBancaria.depositarDinero(10000.00);
        Assertions.assertEquals(30000.00, cuentaBancaria.getDineroDepositado());
    }

    @Test
    public void retirarDineroTest() {
        cuentaBancaria.depositarDinero(20000.00);

        cuentaBancaria.retirarDinero(10000.00);
        Assertions.assertEquals(10000.00, cuentaBancaria.getDineroDepositado());

        cuentaBancaria.retirarDinero(10000.00);
        Assertions.assertEquals(0.00, cuentaBancaria.getDineroDepositado());
    }

    @Test
    public void depositarMontoNuloTest() {
        cuentaBancaria.depositarDinero(15000.00);

        Exception exceptionDeposito = Assertions.assertThrows(CuentaBancariaException.class, () -> {
            cuentaBancaria.depositarDinero(-10000.00);
        });

        Assertions.assertEquals("El monto debe ser mayor que cero.", exceptionDeposito.getMessage());

    }

    @Test
    public void retirarMontoNuloTest() {
        cuentaBancaria.depositarDinero(15000.00);

        Exception exceptionRetiro = Assertions.assertThrows(CuentaBancariaException.class, () -> {
            cuentaBancaria.retirarDinero(-10000.00);
        });

        Assertions.assertEquals("El monto debe ser mayor que cero.", exceptionRetiro.getMessage());
    }

    @Test
    public void retirarMontoMayorDisponibleTest() {
        cuentaBancaria.depositarDinero(10000.00);

        Exception exception = Assertions.assertThrows(CuentaBancariaException.class, () -> {
            cuentaBancaria.retirarDinero(20000.00);
        });

        Assertions.assertEquals("El retiro excede su capital.", exception.getMessage());
    }
}