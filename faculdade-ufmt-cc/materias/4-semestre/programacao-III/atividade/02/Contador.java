public class Contador {
    public static int totalObjetos = 0;

    // Construtor
    public Contador() {
        totalObjetos++;
    }
    // Função para exibir o total
    public static void mostrarTotal() {
        System.out.println("Total de objetos criados: " + totalObjetos);
    }
    public static void main(String[] args) {
        // Criando os objetos
        Contador obj1 = new Contador();
        Contador obj2 = new Contador();
        Contador obj3 = new Contador();
        Contador obj4 = new Contador();
        Contador obj5 = new Contador();
        

        // Chamando a função Contador, que no caso é o construtor
        Contador.mostrarTotal();
    }
}
/* Crie uma classe Contador que possui:  Um atributo estático totalObjetos para 
contar quantos objetos foram criados;  Um construtor que incremente esse 
contador sempre que um novo objeto for instanciado; Um método estático 
mostrarTotal() que exibe o total de objetos criados. No main, crie alguns objetos e 
depois exiba o total utilizando o método estático. */