import java.util.ArrayList;
import java.util.Iterator;

public class ListaAlunos {
    public static void main(String[] args) {
        // Criando a ArrayList de Strings
        ArrayList<String> listaNomes = new ArrayList<>();

        // Add nomes para prrencher a lista 
        listaNomes.add("Ana");
        listaNomes.add("Bruno");
        listaNomes.add("Carlos");
        listaNomes.add("Daniela");
        listaNomes.add("Eduardo");

        // Mensagem para saber a primeira entrada de lista antes da remoção
        System.out.println("Lista Original:");

        // 3. Usando o Iterator para percorrer e imprimir
        Iterator<String> iterador = listaNomes.iterator();
        while (iterador.hasNext()) {
            String nome = iterador.next();
            System.out.println(nome);
        }

        // Tirando um nome da lista 
        listaNomes.remove("Carlos");

        // Exibindo a lista atualizada depois da remoção
        System.out.println("\nLista Atualizada após remover 'Carlos':");
        System.out.println(listaNomes);
    }
}
/* Crie uma ArrayList<String> para armazenar nomes de alunos. Adicione pelo menos 5 
nomes. Use um Iterator para percorrer e imprimir cada nome da lista. Em seguida, 
remova um nome e exiba novamente a lista atualizada. */