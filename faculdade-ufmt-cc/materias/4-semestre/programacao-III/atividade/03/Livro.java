public class Livro {
    // Atributos
    String titulo;
    String autor;

    // Construtor com parametros
    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    // Construtor sem parametros
    public Livro() {
        this.titulo = "titulo"; // Poderia ser Default
        this.autor = "autor"; // Poderia ser Default
    }
    // Função principal
    public static void main(String[] args){
        System.out.println("Sem parâmetros: ");
        Livro l1 = new Livro();
        System.out.println("Livro - 1: " + l1.titulo + " por " + l1.autor);
        
        //=======================================================================
        
        System.out.println("Com parâmetros: ");
        // Instânciar a classe livro atribuindo valor aos construtores
        Livro l2 = new Livro("PAA", "Cormen");
        System.out.println("Livro - 2: " + l2.titulo + " por " + l2.autor);
    }
}
/* 1. Crie uma classe Livro com os atributos titulo e autor. Implemente dois 
construtores:  Um sem parâmetros que define valores padrão. Um com 
parâmetros para inicializar os atributos.  No método main, instancie dois 
objetos utilizando os dois construtores diferentes e exiba os dados. */