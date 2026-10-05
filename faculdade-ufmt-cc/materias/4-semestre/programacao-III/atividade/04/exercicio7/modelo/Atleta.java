package exercicio7.modelo;

public abstract class Atleta {
    protected String nome;
    protected int idade;
    protected NivelAtleta nivel;

    public Atleta(String nome, int idade, NivelAtleta nivel) {
        setNome(nome);
        setIdade(idade);
        setNivel(nivel);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do atleta não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public void setIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade do atleta não pode ser negativa.");
        }
        this.idade = idade;
    }

    public void setNivel(NivelAtleta nivel) {
        if (nivel == null) {
            throw new IllegalArgumentException("O nível do atleta deve ser informado.");
        }
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public NivelAtleta getNivel() {
        return nivel;
    }

    public abstract void exibirModalidades();

    public void exibirInformacoes() {
        System.out.printf("Atleta: %-18s | Idade: %2d anos | Nível: %-12s | ", nome, idade, nivel);
        exibirModalidades();
    }
}
