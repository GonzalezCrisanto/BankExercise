package org.example.bank.model;

public class CuentaCorriente extends Cuenta{

    public CuentaCorriente(double saldo, String numeroCuenta) {
        super(saldo, numeroCuenta);
    }

    //Sobreescribimos el método retirar heredado de Cuenta
    @Override
    public void retirar(double monto) {
        if (getSaldo() - monto >= -1000) {
            super.setSaldo(getSaldo() - monto);
        } else {
            System.out.println("Límite de descubierto alcanzado");
        }
    }
}
