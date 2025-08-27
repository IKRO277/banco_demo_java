package model.contas;

import model.Cliente;
import model.contas.Icontas.IConta;

public abstract class Conta implements IConta {

    protected static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;


    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;


    public Conta(Cliente cliente) {
        agencia = AGENCIA_PADRAO;
        numero = SEQUENCIAL++;
        this.cliente = cliente;
    };

    @Override
    public void sacar(double valor) {
        saldo -= valor;
    };

    @Override
    public void depositar(double valor) {
        saldo += valor;
    };

    @Override
    public void transferir(double valor, Conta contaDestino) {
        this.sacar(valor);
        contaDestino.depositar(saldo);
    };

    public int getAgencia() {
        return agencia;
    };


    public int getNumero() {
        return numero;
    };

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void imprimirExtratoComum() {
        StringBuilder sb = new StringBuilder();
        sb.append("Agência: ");
        sb.append(agencia);
        sb.append("\nNumero: ");
        sb.append(numero);
        sb.append("\nSaldo: ");
        sb.append(saldo);
        System.out.println(sb);
    }
}
