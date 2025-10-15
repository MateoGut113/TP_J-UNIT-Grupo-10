package org.example.entidades;

public class Cliente {
    private final String numeroCliente;
    private final String nombre;
    private final String apellido;
    private final int dni;
    private CuentaBancaria cuentaBancaria;

    public Cliente(String numeroCliente, String nombre, String apellido, int dni) {
        this.numeroCliente = numeroCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.cuentaBancaria = new CuentaBancaria(this);
    }

    public String getNumeroCliente() {
        return numeroCliente;
    }

    public int getDni() {
        return dni;
    }

    public CuentaBancaria getCuentaBancaria() {
        return cuentaBancaria;
    }
}
