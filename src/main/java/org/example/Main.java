package org.example;

import org.example.entidades.Cliente;
import org.example.entidades.CuentaBancaria;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n---> Ejercicio Cuenta Bancaria: <---");

        Cliente cliente = new Cliente("C-123", "Pedro", "Gomez", 30345678);
        System.out.println("\nCliente registrado, numero cliente: "+cliente.getNumeroCliente());

        CuentaBancaria cuentaBancaria = cliente.getCuentaBancaria();
        cuentaBancaria.depositarDinero(10000.00);

        cuentaBancaria.depositarDinero(10000.00);

        cuentaBancaria.retirarDinero(5000.00);

        System.out.println("\nEl dinero disponible del cliente: " +cliente.getNumeroCliente()+ ", numero de cuenta: " +cuentaBancaria.getNumeroCuenta()+ ", es de: $"+ cuentaBancaria.getDineroDepositado());

        //--------------------------------

    }
}