package exercicio1;

public class PrincipalExercicio1 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 1: SISTEMA DE CONTAS BANCÁRIAS ===");

        ContaBancaria cc = new ContaCorrente("Carlos Silva", 100.00);
        ContaBancaria cp = new ContaPoupanca("Ana Souza", 150.00);

        cc.exibirSaldo();
        cp.exibirSaldo();
        System.out.println("-------------------------------------------------");

        // Realizando depósitos
        cc.depositar(50.00);
        cp.depositar(50.00);
        System.out.println("-------------------------------------------------");

        // Realizando saques válidos
        cc.sacar(49.00); // Cobra 49 + 1 = 50. Restam 100.00
        cp.sacar(100.00); // Sem taxa. Restam 100.00
        System.out.println("-------------------------------------------------");

        // Testando situações de saque inválido (considerando a taxa na Conta Corrente)
        cc.sacar(100.00); // Inválido pois precisa de 101.00 (100 + 1 de taxa)
        cp.sacar(120.00); // Inválido pois saldo é 100.00
        System.out.println("-------------------------------------------------");

        // Exibindo saldos finais
        System.out.println("Saldos Finais:");
        cc.exibirSaldo();
        cp.exibirSaldo();
    }
}
