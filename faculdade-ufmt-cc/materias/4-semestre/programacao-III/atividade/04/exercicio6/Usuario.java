package exercicio6;

public class Usuario {
    private String nome;
    private NivelAcesso nivelAcesso;

    public Usuario(String nome, NivelAcesso nivelAcesso) {
        this.nome = nome;
        this.nivelAcesso = nivelAcesso;
    }

    public String getNome() {
        return nome;
    }

    public NivelAcesso getNivelAcesso() {
        return nivelAcesso;
    }

    public boolean verificarPermissao(String recurso) {
        if (recurso == null) return false;
        String rec = recurso.toUpperCase();

        switch (nivelAcesso) {
            case BASICO:
                return rec.equals("CONSULTAR");
            case INTERMEDIARIO:
                return rec.equals("CONSULTAR") || rec.equals("EDITAR");
            case ADMIN:
                return rec.equals("CONSULTAR") || rec.equals("EDITAR") || rec.equals("GERENCIAR_USUARIOS");
            default:
                return false;
        }
    }

    public void testarAcesso(String recurso) {
        boolean permitido = verificarPermissao(recurso);
        System.out.printf("Usuário: %-10s | Nível: %-13s | Recurso: %-18s -> %s%n",
                nome, nivelAcesso, recurso, (permitido ? "ACESSO PERMITIDO" : "ACESSO NEGADO"));
    }
}
