import java.util.ArrayList;
import java.util.Iterator;

public class CadastroPessoa {
    // Funçãoo cadastrar nome 
    ArrayList<String> nomes = new ArrayList<String>();

    // Função add nome na lista
    public void CadastrarNome(String nome) {
        if(validarNome(nome)) {
            nomes.add(nome);
            System.out.println("Nome cadastrado com sucesso: " + nome);
        } else {
            System.out.println("Nome inválido. O nome deve ter pelo menos 3 caracteres e não pode ser nulo ou vazio.");
        }
    } 
    // Método estático de validação
    public static boolean validarNome(String nome) {
        return nome != null && !nome.trim().isEmpty() && nome.trim().length() >= 3;
    }
    // Método de busca utilizando Iterator
    public static boolean buscarNome(ArrayList<String> lista, String nomeBusca) {
        if (nomeBusca == null) return false;
        
        Iterator<String> it = lista.iterator();
        while (it.hasNext()) {
            String nomeAtual = it.next();
            // Verifica ignorando maiúsculas e minúsculas
            if (nomeAtual.equalsIgnoreCase(nomeBusca)) {
                return true; 
            }
        }
        return false;
    }
    // Função principal
    public static void main(String[] args) {
        // Instanciando a classe (nome alterado para evitar conflito com a lista)
        CadastroPessoa cadastro = new CadastroPessoa();

        // Adicionando 4 nomes válidos à lista
        cadastro.CadastrarNome("Carlos");
        cadastro.CadastrarNome("Eduardo");
        cadastro.CadastrarNome("Matheus");
        cadastro.CadastrarNome("Paulo");

        // Testando a busca (simulando a busca por "carlos" em minúsculo)
        String termoBusca = "carlos";
        boolean encontrou = buscarNome(cadastro.nomes, termoBusca);

        System.out.println("---------------------------------");
        if (encontrou) {
            System.out.println("Resultado: Usuário '" + termoBusca + "' FOI encontrado na lista!");
        } else {
            System.out.println("Resultado: Usuário '" + termoBusca + "' NÃO foi encontrado.");
        }
    }
}
/* Exercício 7 DESAFIO INTEGRADOR
Validador de Cadastro e Busca em Lista
Desenvolva uma classe  CadastroPessoa  que integre validação de Strings e busca em coleções: 
Crie uma lista  ArrayList<String>  para cadastrar nomes de usuários.
Implemente um método estático  validarNome(String nome)  que retorna  true  apenas se o nome não for nulo,
não estiver vazio e possuir pelo menos 3 caracteres (dica: utilize  trim()  e  length() ).
Adicione 4 nomes válidos à lista.
Crie um método de busca que receba a lista e uma String de busca, percorrendo a lista com  Iterator  para
verificar se existe algum usuário cujo nome seja igual (ignorando maiúsculas e minúsculas via 
equalsIgnoreCase() ). */