package org.example.entidades;

import java.util.Objects;

public class CuentaBancaria {
    private final String numeroCuenta;
    private Double dineroDepositado = 0.00;

    public CuentaBancaria(Cliente cliente) {
        this.numeroCuenta = generarNumeroCuenta(cliente);
    }

    private String generarNumeroCuenta(Cliente cliente) {
        return "NC-" + cliente.getDni();
    }

    public void depositarDinero(Double dineroParaDepositar){
        this.dineroDepositado = this.dineroDepositado + validarDinero(dineroParaDepositar);
    }

    public void retirarDinero (Double dineroParaRetirar){
        if (dineroParaRetirar > dineroDepositado) {
            throw new CuentaBancariaException("El retiro excede su capital.");
        } else {
            this.dineroDepositado = this.dineroDepositado - validarDinero(dineroParaRetirar);
        }
    }
    private Double validarDinero (Double validacionDinero) {
        Objects.requireNonNull(validacionDinero, "El monto no puede ser nulo.");

        if (validacionDinero <= 0.00) {
            throw new CuentaBancariaException("El monto debe ser mayor que cero.");
        }

        return validacionDinero;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public Double getDineroDepositado() {
        return dineroDepositado;
    }
}
