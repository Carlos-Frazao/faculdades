public class Texto {
        public static void main(String[] args) {
        // declarando a mensagem 
        String texto = " Programação Orientada a Objetos com Java ";

        // Saída de dados
        // Removendo os espaços em brancos
        System.out.println("Comprimento: " + texto.trim());

        // Retornando o número de caracteres da frase
        System.out.println("Comprimento: " + texto.length());

        // Exibindo a frase toda em maiúscula
        System.out.println("Comprimento: " + texto.toUpperCase());

        // Trocando a palavra Java por Linguagem Java
        System.out.println("Comprimento: " + texto.replace("Java", "Linguagem Java"));

        // Exibindo o caractere da posição 5 da frase [r]
        System.out.println("Comprimento: " + texto.charAt(5));
        }
}
