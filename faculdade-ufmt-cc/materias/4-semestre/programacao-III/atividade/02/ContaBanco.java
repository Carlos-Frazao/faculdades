import java.util.ArrayList;
import java.util.Iterator;

public class ContaBanco {
    // Atributos da classe
    private int numero;
    private String titular;
    private double saldo;

    // Atributos estáticos para armazenar múltiplas contas
    private ArrayList<ContaBanco> contas = new ArrayList<>();

    // Função para adicionar uma nova conta
    public void adicionarConta(int numero, String titular, double saldo) {
        ContaBanco novaConta = new ContaBanco();
        novaConta.numero = numero;
        novaConta.titular = titular;
        novaConta.saldo = saldo;
        contas.add(novaConta);
    }

    // Função principal
    public static void main(String[] args) {
        ContaBanco banco = new ContaBanco();

        // Adicionando 3 contas
        banco.adicionarConta(1, "João Silva", 1500.00);
        banco.adicionarConta(2, "Maria Oliveira", 2500.50);
        banco.adicionarConta(3, "Carlos Souza", 3200.75);

        // Utilizando Iterator para percorrer a lista de contas
        Iterator<ContaBanco> iterator = banco.contas.iterator();
        double saldoTotal = 0.0;

        System.out.println("Detalhes das Contas Bancárias:");
        while (iterator.hasNext()) {
            ContaBanco conta = iterator.next();
            System.out.println("Número da Conta: " + conta.numero + ", Titular: " + conta.titular);
            saldoTotal += conta.saldo;
        }

        // Exibindo o saldo total acumulado no banco
        System.out.printf("Saldo Total Acumulado no Banco: R$ %.2f%n", saldoTotal);
    }
}
/* Exercício 6 ARRAYLIST COM OBJETOS
PERSONALIZADOS
Sistema de Gerenciamento de Contas Bancárias
Com base no exemplo de  Conta  visto em aula, crie uma classe  ContaBancaria  com os atributos  numero
(int),  titular  (String) e  saldo  (double). 
Crie um  ArrayList<ContaBancaria>  para armazenar múltiplas contas.
Adicione 3 contas distintas na lista.
Utilize um  Iterator  para percorrer a lista de contas, exibir o número e o titular de cada conta, e calcular a soma
total do saldo de todas as contas da lista.
Ao final, exiba o saldo total acumulado no banco. */