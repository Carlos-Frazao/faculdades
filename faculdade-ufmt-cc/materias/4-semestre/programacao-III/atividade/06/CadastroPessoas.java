import java.util.HashMap;
import java.util.Scanner;

public class CadastroPessoas {
    public static void main(String[] args) {
        HashMap<String, Integer> pessoas = new HashMap<>();
        Scanner scan = new Scanner(System.in);
        
        // Injetando logo 5 pessoas pra testar a base
        pessoas.put("Elliot", 28);
        pessoas.put("Angela", 27);
        pessoas.put("Darlene", 25);
        pessoas.put("Tyrell", 30);
        pessoas.put("Leon", 35);
        
        System.out.print("Qual nome você quer consultar a idade? ");
        String busca = scan.nextLine();
        
        if (pessoas.containsKey(busca)) {
            System.out.println("A idade de " + busca + " é: " + pessoas.get(busca));
        } else {
            System.out.println("Nome não cadastrado no banco de dados.");
        }
        
        System.out.print("\nQual nome você quer remover do sistema? ");
        String remover = scan.nextLine();
        
        // Se a chave não existir, o remove retorna null
        if (pessoas.remove(remover) != null) {
            System.out.println(remover + " foi deletado(a).");
        } else {
            System.out.println("Pessoa não encontrada pra remoção.");
        }
        
        System.out.println("Mapa final atualizado: " + pessoas);
        scan.close();
    }
}

/* 3. Cadastro e Consulta de Pessoas

Implemente um programa que utilize um HashMap<String, Integer> para armazenar nomes e
idades.

Permita cadastrar pelo menos cinco pessoas. Em seguida, solicite um nome e:

• Exiba a idade correspondente, caso o nome exista.

• Informe quando o nome não estiver cadastrado.

• Permita remover uma pessoa pelo nome e exiba o mapa atualizado.

Utilize put(), get(), remove() e containsKey(). */