public class Produto {
    int id;
    String nome;  
    double preco; 
    
    public Produto(int Id, String Nome, double Preco) {
        id = Id;
        nome = Nome;
        preco = Preco;
    }

    public void aplicarDesconto(double porcentagem) {
        preco -= preco * porcentagem / 100;
    }

    public void exibirDetalhes() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + String.format("%.2f", preco));
    }

    public static void main(String[] args) {
    
    Produto produto1 = new Produto(1, "Mochila", 150.00);
    Produto produto2 = new Produto(2, "Caderno", 30.00);
    
    // Colocando o desconto 
    produto1.aplicarDesconto(10);
    produto2.aplicarDesconto(15);
    
    // Saída de dados dos produtos 
    System.out.println("Detalhes do Produto 1:");
    produto1.exibirDetalhes();
    System.out.println("\nDetalhes do Produto 2:");
    produto2.exibirDetalhes();
    }
}
/* Exercício 5
Classe Produto e Operações Financeiras
Crie uma classe chamada  Produto  com os atributos:  id  (int),  nome  (String) e  preco  (double). 
Implemente o método  aplicarDesconto(double porcentagem)  que atualiza o preço do produto aplicando a
porcentagem de desconto informada.
Implemente o método  exibirDetalhes()  mostrando o id, nome e preço formatado.
No  main , crie dois objetos  Produto , aplique um desconto de 10% no primeiro produto e 15% no segundo, e
exiba os detalhes atualizados de ambos. */