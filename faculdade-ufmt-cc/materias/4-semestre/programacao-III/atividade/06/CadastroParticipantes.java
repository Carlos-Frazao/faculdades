import java.util.HashSet;
import java.util.Scanner;

public class CadastroParticipantes {
    public static void main(String[] args) {
        HashSet<String> participantes = new HashSet<>();
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Cadastro pro evento. Digita 'fim' pra encerrar.");
        
        while (true) {
            System.out.print("Nome: ");
            String nome = scan.nextLine();
            
            if (nome.equalsIgnoreCase("fim")) break;
            
            if (!participantes.add(nome)) {
                System.out.println(">> Aviso: Esse nome já está inscrito, dupla tentativa bloqueada.");
            }
        }
        
        System.out.println("\nLista de confirmados: " + participantes);
        System.out.println("Total de pessoas distintas: " + participantes.size());
        
        System.out.print("\nQuer checar a inscrição de alguém? Digita o nome: ");
        String checar = scan.nextLine();
        
        if (participantes.contains(checar)) {
            System.out.println(">> " + checar + " tá na lista do evento.");
        } else {
            System.out.println(">> " + checar + " não se inscreveu.");
        }
        scan.close();
    }
}

/* 5. Cadastro de Participantes sem Duplicatas

Desenvolva um programa para registrar participantes de um evento utilizando HashSet<String>.

O programa deve permitir inserir nomes até que o usuário digite "fim". Depois:

• Exiba os participantes únicos.

• Informe quantos participantes distintos foram registrados.

• Peça o nome de um participante e verifique se ele está inscrito.

Considere o comportamento do conjunto quando um nome é informado mais de uma vez. */