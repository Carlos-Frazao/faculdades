public class ContaBancaria {
    
    // Atributo da classe
    int numero;

    // Construtor para inicializar o número da conta
    public ContaBancaria(int numero) {
        this.numero = numero;
    }

    // Sobrescrevendo o método toString()
    @Override
    public String toString() {
        return "ContaBancaria [Número da Conta = " + numero + "]";
    }

    // Sobrescrevendo o método equals()
    @Override
    public boolean equals(Object obj) {
        // Se for o mesmo objeto na memória, são iguais
        if (this == obj) return true;
        
        // Se o objeto for nulo ou não for da mesma classe, são diferentes
        if (obj == null || getClass() != obj.getClass()) return false;
        
        // Converte o objeto genérico para ContaBancaria e compara os números
        ContaBancaria outraConta = (ContaBancaria) obj;
        return this.numero == outraConta.numero;
    }

    // Função principal
    public static void main(String[] args) {
        
        // 1. Crie duas contas com números iguais
        ContaBancaria conta1 = new ContaBancaria(12345);
        ContaBancaria conta2 = new ContaBancaria(12345);

        // Compare com equals() e exiba o resultado
        System.out.println("Comparando as contas com equals(): " + conta1.equals(conta2)); 
        // Vai retornar 'true' porque ensinamos o equals a olhar para o 'numero'

        // Imprima um objeto diretamente para verificar o toString()
        System.out.println("Imprimindo a conta1: " + conta1);
    }
}
/* 6. Crie uma classe ContaBancaria com o atributo numero. Sobrescreva os 
métodos toString() e equals(): Teste no main: Crie duas contas com 
números iguais e compare com equals(). Imprima um objeto diretamente 
para verificar o funcionamento do toString(). */