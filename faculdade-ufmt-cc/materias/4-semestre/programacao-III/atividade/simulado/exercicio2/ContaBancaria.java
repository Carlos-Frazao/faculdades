package exercicio2;

import java.util.Objects;

public class ContaBancaria {
    // 1. Atributos privados
    private int numero;
    private String titular;

    // 2. Sobrecarga de Construtores: sem parâmetros (valores padrão)
    public ContaBancaria() {
        this.numero = 0;
        this.titular = "Sem Titular";
    }

    // 2. Sobrecarga de Construtores: com parâmetros
    public ContaBancaria(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
    }

    // 3. Métodos públicos getters e setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    // 4. Sobrescrita do método toString()
    @Override
    public String toString() {
        return "ContaBancaria [Número: " + numero + ", Titular: " + titular + "]";
    }

    // 5. Sobrescrita do método equals(Object obj) comparando pelo número da conta
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContaBancaria outraConta = (ContaBancaria) obj;
        return this.numero == outraConta.numero;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

    // Método main para teste
    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria(1010, "Carlos");
        ContaBancaria c2 = new ContaBancaria(1010, "Carlos Eduardo");
        ContaBancaria c3 = new ContaBancaria();

        System.out.println(c1);
        System.out.println(c3);
        System.out.println("c1 é igual a c2? " + c1.equals(c2));
    }
}