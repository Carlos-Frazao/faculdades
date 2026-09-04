// Criando a classe CARRO
public class Carro {
    private String marca;
    private String modelo;
    private int ano;

    // Aqui é o construtor do carro
    public Carro(String marca, String modelo, int ano){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    // Criando o exibirInfor para instânciar no main
    public void exibirInfo(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    // Criando a função principal para instânciar os carro aqui dentro
    public static void main(String[] args){
        Carro carro1 = new Carro("Volvo", "Não sei modelo de carro volvo", 2001);
        Carro carro2 = new Carro("BMW", "Não sei modelo de carro bmw", 2002);

        // Exibindo as informações
        carro1.exibirInfo();
        carro2.exibirInfo();
    }

}
/*Crie uma classe chamada Carro com os seguintes atributos: marca (String), 
modelo (String), ano (int). Adicione um método exibirInfo() que imprime as 
informações do carro. No método main, crie duas instâncias de Carro e chame o 
método exibirInfo() para cada uma. */



