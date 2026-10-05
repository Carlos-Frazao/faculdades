package exercicio7.principal;

import exercicio7.interfaces.Ciclista;
import exercicio7.interfaces.Corredor;
import exercicio7.interfaces.Nadador;
import exercicio7.modelo.Atleta;
import exercicio7.modelo.CorredorProfissional;
import exercicio7.modelo.NadadorProfissional;
import exercicio7.modelo.NivelAtleta;
import exercicio7.modelo.Triatleta;

public class PrincipalExercicio7 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 7: DESAFIO INTEGRADOR - PLATAFORMA ESPORTIVA ===");

        // 1. Criando pelo menos quatro atletas utilizando referências da classe abstrata Atleta
        Atleta a1 = new CorredorProfissional("Usain Silva", 28, NivelAtleta.PROFISSIONAL);
        Atleta a2 = new NadadorProfissional("César Cielo Jr", 22, NivelAtleta.AMADOR);
        Atleta a3 = new Triatleta("Luisa Baptista", 26, NivelAtleta.PROFISSIONAL);
        Atleta a4 = new Triatleta("Pedro Gomes", 19, NivelAtleta.NOVATO);

        Atleta[] atletas = {a1, a2, a3, a4};

        // 2. Apresentando todas as informações e nível de cada atleta
        System.out.println("
--- Lista de Atletas Cadastrados ---");
        for (Atleta atleta : atletas) {
            atleta.exibirInformacoes();
        }

        // 3. Utilizando referências das interfaces para executar modalidades
        System.out.println("
--- Executando Modalidades via Referências de Interfaces ---");
        for (Atleta atleta : atletas) {
            if (atleta instanceof Nadador) {
                Nadador nadador = (Nadador) atleta;
                nadador.nadar();
            }
            if (atleta instanceof Ciclista) {
                Ciclista ciclista = (Ciclista) atleta;
                ciclista.pedalar();
            }
            if (atleta instanceof Corredor) {
                Corredor corredor = (Corredor) atleta;
                corredor.correr();
            }
            System.out.println("------------------------------------------------------------");
        }

        // 4. Demonstração explícita de polimorfismo com múltiplas interfaces para um mesmo objeto Triatleta
        System.out.println("
--- Demonstração de Múltiplas Interfaces no Triatleta ---");
        Triatleta tri = new Triatleta("Carla Nunes", 30, NivelAtleta.PROFISSIONAL);
        Corredor refCorredor = tri;
        Nadador refNadador = tri;
        Ciclista refCiclista = tri;

        refNadador.nadar();
        refCiclista.pedalar();
        refCorredor.correr();

        // 5. Desafio adicional: Testando validações de nome vazio e idade negativa
        System.out.println("
--- Teste de Validações (Desafio Adicional) ---");
        try {
            new CorredorProfissional("", 25, NivelAtleta.NOVATO);
        } catch (IllegalArgumentException e) {
            System.out.println("Validação capturada com sucesso (Nome vazio): " + e.getMessage());
        }

        try {
            new NadadorProfissional("Bruno", -5, NivelAtleta.AMADOR);
        } catch (IllegalArgumentException e) {
            System.out.println("Validação capturada com sucesso (Idade negativa): " + e.getMessage());
        }
    }
}
