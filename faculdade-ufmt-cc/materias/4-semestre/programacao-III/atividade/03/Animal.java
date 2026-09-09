public class Animal {

    // Método que será sobrescrito
    public void emitirSom() {
        System.out.println("Som de animal indefinido...");
    }

    // Função principal
    public static void main(String[] args) {
        
        // Criando o array de Animal contendo um Cachorro e um Gato
        Animal[] animais = { new Cachorro(), new Gato() };

        // Percorrendo o array e chamando emitirSom() para cada um
        for (Animal animal : animais) {
            animal.emitirSom(); // O Java sabe qual som emitir baseado no objeto real
        }
    }
}

// Subclasse Cachorro
class Cachorro extends Animal {
    @Override // Boa prática colocar para indicar a sobrescrita
    public void emitirSom() {
        System.out.println("Cachorro faz: Au au!");
    }
}

// Subclasse Gato
class Gato extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Gato faz: Miau!");
    }
}
/* 4. Crie uma classe Animal com um método emitirSom(). Crie duas 
subclasses: Cachorro e Gato.  Sobrescreva o método emitirSom() para 
imprimir sons diferentes.  No main, crie um array de Animal contendo um 
Cachorro e um Gato, e percorra chamando emitirSom() para cada um. */