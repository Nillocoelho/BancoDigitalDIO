package models;

import exceptions.SaldoInsuficienteException;

public abstract class Conta {
    protected Cliente cliente;
    protected int numero;
    protected double saldo;
    private static int contador = 1;

    public Conta(Cliente cliente) {
        this.cliente = cliente;
        this.numero = contador++;
        this.saldo = 0.0;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso.");
        } else {
            throw new SaldoInsuficienteException("Saldo insuficiente para saque.");
        }
    }

    public void transferir(double valor, Conta destino) throws SaldoInsuficienteException {
        this.sacar(valor);
        destino.depositar(valor);
        System.out.println("Transferência de R$" + valor + " para conta " + destino.getNumero() + " realizada.");
    }

    public abstract void imprimirExtrato();
}
