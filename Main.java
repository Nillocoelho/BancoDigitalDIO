import models.*;
import exceptions.SaldoInsuficienteException;

public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Danillo Coelho", "123.456.789-00");
        Cliente cliente2 = new Cliente("Maria Silva", "987.654.321-00");

        Conta conta1 = new ContaCorrente(cliente1);
        Conta conta2 = new ContaPoupanca(cliente2);

        conta1.depositar(1000);
        conta2.depositar(500);

        try {
            conta1.sacar(200);
            conta1.transferir(300, conta2);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }

        conta1.imprimirExtrato();
        conta2.imprimirExtrato();
    }
}
