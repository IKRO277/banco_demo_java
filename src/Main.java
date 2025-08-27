import model.Banco;
import model.Cliente;
import model.contas.Conta;
import model.contas.ContaCorrente;
import model.contas.ContaPoupanca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Iniciando Sistema bancário...");

        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();

        Cliente cliente1 = new Cliente("pedro", "pedro@gmail.com\"", "1234");
        Cliente cliente2 = new Cliente("joao", "joao@gmail.com\"", "4321");

        Conta conta1 = new ContaCorrente(cliente1);
        Conta conta2 = new ContaPoupanca(cliente2);

        banco.addConta(conta1);
        banco.addConta(conta2);

        int decisao;

        do {

            banco.inicializacao();
            decisao = sc.nextInt();
            banco.sistemaBancario(decisao);

        } while (decisao != 0);

    }
}