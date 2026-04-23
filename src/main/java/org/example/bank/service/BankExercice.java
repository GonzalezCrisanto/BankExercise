package org.example.bank.service;

import org.example.bank.model.CajaAhorro;
import org.example.bank.model.Cuenta;
import org.example.bank.model.CuentaCorriente;

public class BankExercice {

    public static void main(String[] args) {

        CajaAhorro caja = new CajaAhorro(1000, "CA123");
        CuentaCorriente cuenta = new CuentaCorriente(500, "CC456");

        System.out.println("--- Depositar en Caja de Ahorro ---");
        caja.depositar(500);
        caja.mostrarSaldo();

        System.out.println("--- Retirar de Caja de Ahorro ---");
        caja.retirar(200);
        caja.mostrarSaldo();

        System.out.println("--- Transferencia ---");
        Cuenta.transferir(caja, cuenta, 300);

        System.out.println("--- Saldo final Caja ---");
        caja.mostrarSaldo();

        System.out.println("--- Saldo final Cuenta Corriente ---");
        cuenta.mostrarSaldo();

        System.out.println("--- Prueba retirar mas del permitido Cuenta Corriente ---");
        cuenta.retirar(1300); // permite hasta -1000
        cuenta.mostrarSaldo();
    }
}
