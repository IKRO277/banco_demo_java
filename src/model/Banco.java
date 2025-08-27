package model;
import model.contas.Conta;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Banco {

    private String nome;
    private ArrayList<Cliente> clientes;
    private ArrayList<Conta> contas;
    Scanner sc;

    public Banco() {
        this.nome = "Banco Aleatório";
        this.clientes = new ArrayList<>();
        this.contas = new ArrayList<>();
        this.sc = new Scanner(System.in);
    }

    public String getNome() {
        return nome;
    };

    public void setNome(String nome) {
        this.nome = nome;
    };

    public List<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Conta> getContas() {
        return contas;
    }

    public void addCliente() {
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Digite seu email: ");
        String email = sc.nextLine();
        System.out.println("Digite seu senha: ");
        String senha = sc.nextLine();
        this.clientes.add(new Cliente(nome, email, senha));
    }

    public void addConta(Conta conta) {
        this.contas.add(conta);
    }

    public void inicializacao() {
        System.out.println("Criar uma conta ? Digite 1 para continuar" +
                "Realizar depósito ou saque? clique 2 para continuar" +
                "Imprimir extrato da conta? clique 3 para continuar" +
                "Desligar sistema ? Digite 0 para finalizar");
    }

    public boolean validacaoSenha(String senha, Cliente cliente) {
        return Objects.equals(senha, cliente.getSenha());
    }

    public Cliente buscaCliente(String nome) {
        for (Cliente cliente : clientes) {
            if (cliente.getNome().equals(nome)) {
                return cliente;
            }
        }
        return null;
    }

    public Conta buscaConta(Cliente cliente) {
        for (Conta conta : contas) {
            if (conta.getCliente().equals(cliente)) {
                return conta;
            }
        }
        return null;
    }

    public boolean verificacaoCliente(String senha, String nome) {

        if (buscaCliente(nome) != null) {
            return validacaoSenha(senha, buscaCliente(nome));
        }
        return false;
    }

    public void saqueOuDeposito(Conta contaAtual) {
        System.out.println("Digite entre: sacar ou depositar");
        String decisaoAtual = sc.next();

        if(decisaoAtual.equals("sacar")) {
              System.out.println("Digite o valor que deseja sacar: ");
              double saque = sc.nextDouble();
               contaAtual.sacar(saque);
        } else if(decisaoAtual.equals("depositar")) {
               System.out.println("Digite o valor que deseja depositar: ");
               double deposito = sc.nextDouble();
               contaAtual.depositar(deposito);
        }
        contaAtual.imprimirExtratoComum();
    }

    public void sistemaBancario(int valorDecisao) {
        if (valorDecisao == 0) return;
        System.out.println("informe o nome do cliente");
        String nome = sc.next();
        System.out.println("informe o senha do cliente");
        String senha = sc.next();
        if (!verificacaoCliente(senha, nome)) return;

        if (valorDecisao == 1) {
            addCliente();
        }
        if (valorDecisao == 2) {
            Conta contaAtual = buscaConta(buscaCliente(nome));
            saqueOuDeposito(contaAtual);
            return;
        }
        if (valorDecisao == 3) {
          Conta contaAtual = buscaConta(buscaCliente(nome));
          contaAtual.imprimirExtratoComum();
        }
    }
}
