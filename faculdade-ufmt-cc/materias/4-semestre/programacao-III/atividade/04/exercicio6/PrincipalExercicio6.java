package exercicio6;

public class PrincipalExercicio6 {
    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIO 6: SISTEMA DE ACESSO COM ENUM ===");

        Usuario uBasico = new Usuario("João", NivelAcesso.BASICO);
        Usuario uInter = new Usuario("Maria", NivelAcesso.INTERMEDIARIO);
        Usuario uAdmin = new Usuario("Roberto", NivelAcesso.ADMIN);

        Usuario[] usuarios = {uBasico, uInter, uAdmin};
        String[] recursos = {"CONSULTAR", "EDITAR", "GERENCIAR_USUARIOS"};

        for (Usuario u : usuarios) {
            for (String r : recursos) {
                u.testarAcesso(r);
            }
            System.out.println("-------------------------------------------------------------------------");
        }
    }
}
