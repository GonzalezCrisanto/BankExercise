package org.example.bank.model;

public abstract class Cuenta {

    private double saldo;
    private String numeroCuenta;

    public Cuenta(double saldo, String numeroCuenta) {
        this.saldo = saldo;
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String depositar(double monto) {
        saldo = saldo + monto;
        return "Saldo depositado com sucesso!";
    }

    public void retirar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    //No puede ser protected porque no puede ser llamado de otro paquete (model--service)
    public void mostrarSaldo(){
        System.out.println("Saldo atual: " + saldo);
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    static public void transferir(Cuenta origen,Cuenta destino, double monto) {
        Cuenta aux = origen;
        if (aux.getSaldo() < monto) {
            System.out.println("Saldo insuficiente");
        }else  {
            destino.setSaldo(destino.getSaldo() + monto);
        }
    }
}
