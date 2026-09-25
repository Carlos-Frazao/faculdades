import java.util.Arrays;

abstract class Produto implements Comparable<Produto> {
    protected String nome;
    protected double preco;
    protected String codigoBarras;

    public Produto(String nome, double preco, String codigoBarras) {
        this.nome = nome;
        this.preco = preco;
        this.codigoBarras = codigoBarras;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + ", Preço: " + preco;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Produto produto = (Produto) obj;
        return codigoBarras.equals(produto.codigoBarras);
    }

    @Override
    public int compareTo(Produto outro) {
        // Implementação inicial para ordenação por nome
        return this.nome.compareTo(outro.nome);
        
        // Para alterar a ordenação por preço, comente a linha acima e descomente a linha abaixo
        // return Double.compare(this.preco, outro.preco);
    }
}

class Livro extends Produto {
    private String autor;

    public Livro(String nome, double preco, String codigoBarras, String autor) {
        super(nome, preco, codigoBarras);
        this.autor = autor;
    }

    @Override
    public String toString() {
        return super.toString() + ", Autor: " + autor;
    }
}

class CD extends Produto {
    private int numeroFaixas;

    public CD(String nome, double preco, String codigoBarras, int numeroFaixas) {
        super(nome, preco, codigoBarras);
        this.numeroFaixas = numeroFaixas;
    }

    @Override
    public String toString() {
        return super.toString() + ", Faixas: " + numeroFaixas;
    }
}

class DVD extends Produto {
    private double duracao;

    public DVD(String nome, double preco, String codigoBarras, double duracao) {
        super(nome, preco, codigoBarras);
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        return super.toString() + ", Duração: " + duracao;
    }
}

public class Loja {
    
    public static void buscarProduto(Produto alvo, Produto[] vetor) {
        boolean encontrado = false;
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i].equals(alvo)) {
                System.out.println("Produto encontrado na posição do vetor: " + i);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Produto não encontrado no vetor.");
        }
    }

    public static void main(String[] args) {
        Produto[] produtos = new Produto[5];
        
        produtos[0] = new Livro("A Arte da Guerra", 15.50, "12345", "Sun Tzu");
        produtos[1] = new CD("The Dark Side of the Moon", 20.00, "67890", 10);
        produtos[2] = new DVD("Matrix", 12.99, "11111", 136.0);
        produtos[3] = new Livro("Os Lusíadas", 25.00, "22222", "Luís de Camões");
        produtos[4] = new CD("Abbey Road", 18.50, "33333", 17);

        System.out.println("Lista original de produtos:");
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }

        System.out.println("\nTestes de Busca:");
        Produto instanciaMesmoCodigo = new Livro("A Arte da Guerra (Cópia)", 15.50, "12345", "Sun Tzu");
        Produto instanciaCodigoDiferente = new Livro("A Arte da Guerra", 15.50, "99999", "Sun Tzu");
        
        System.out.print("Procurando instância com o mesmo código de barras: ");
        buscarProduto(instanciaMesmoCodigo, produtos);
        
        System.out.print("Procurando instância com código de barras diferente: ");
        buscarProduto(instanciaCodigoDiferente, produtos);

        Arrays.sort(produtos);

        System.out.println("\nLista de produtos após ordenação:");
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }
    }
}