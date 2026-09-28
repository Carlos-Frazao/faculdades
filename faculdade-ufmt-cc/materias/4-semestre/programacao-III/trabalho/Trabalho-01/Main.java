import java.util.ArrayList;
import java.util.List;

// Classe Abstrata base
abstract class Dispositivo {
    // Atributos comuns a todos os dispositivos
    protected String marca;
    protected String modelo;
    protected boolean ligado;

    // Construtor
    public Dispositivo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.ligado = false; // Começa sempre desligado
    }

    // Métodos abstratos obrigatórios
    public abstract void ligar();
    public abstract void desligar();
    public abstract void executarFuncao();

    // Método auxiliar para formatar a saída de texto
    public String getIdentificacao() {
        return marca + " " + modelo;
    }
}

// Implementações das Classes Específicas
class Televisao extends Dispositivo {
    public Televisao(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        this.ligado = true;
        System.out.println("A Televisão " + getIdentificacao() + " ligou a telas.");
    }

    @Override
    public void desligar() {
        this.ligado = false;
        System.out.println("A Televisão " + getIdentificacao() + " desligou-se.");
    }

    @Override
    public void executarFuncao() {
        if (ligado) {
            System.out.println("A Televisão " + getIdentificacao() + " está a sintonizar um canal de notícias.");
        } else {
            System.out.println("Não é possível sintonizar canais. A televisão está desligada.");
        }
    }
}

class Computador extends Dispositivo {
    public Computador(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        this.ligado = true;
        System.out.println("O Computador " + getIdentificacao() + " iniciou o arranque do sistema.");
    }

    @Override
    public void desligar() {
        this.ligado = false;
        System.out.println("O Computador " + getIdentificacao() + " encerrou o sistema operativo.");
    }

    @Override
    public void executarFuncao() {
        if (ligado) System.out.println("O Computador " + getIdentificacao() + " está a compilar código Java.");
    }
}

class Celular extends Dispositivo {
    public Celular(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        this.ligado = true;
        System.out.println("O Telemóvel " + getIdentificacao() + " acendeu o ecrã.");
    }

    @Override
    public void desligar() {
        this.ligado = false;
        System.out.println("O Telemóvel " + getIdentificacao() + " apagou o ecrã e bloqueou.");
    }

    @Override
    public void executarFuncao() {
        if (ligado) System.out.println("O Telemóvel " + getIdentificacao() + " está a fazer uma chamada de voz.");
    }
}

class Console extends Dispositivo {
    public Console(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        this.ligado = true;
        System.out.println("A Consola " + getIdentificacao() + " ligou com o som de arranque.");
    }

    @Override
    public void desligar() {
        this.ligado = false;
        System.out.println("A Consola " + getIdentificacao() + " entrou em modo de repouso.");
    }

    @Override
    public void executarFuncao() {
        if (ligado) System.out.println("A Consola " + getIdentificacao() + " está a carregar um jogo em 4K.");
    }
}

class CaixaSom extends Dispositivo {
    public CaixaSom(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void ligar() {
        this.ligado = true;
        System.out.println("A Caixa de Som " + getIdentificacao() + " emitiu o aviso de Bluetooth emparelhado.");
    }

    @Override
    public void desligar() {
        this.ligado = false;
        System.out.println("A Caixa de Som " + getIdentificacao() + " desligou o Bluetooth.");
    }

    @Override
    public void executarFuncao() {
        if (ligado) System.out.println("A Caixa de Som " + getIdentificacao() + " está a reproduzir música no volume máximo.");
    }
}

// Classe Projetor
class Projetor extends Dispositivo {
    public Projetor(String marca, String modelo) {
        super(marca, modelo);
    }

    // Ligando o Projetor
    @Override 
    public void ligar() {
        this.ligado = true;
        System.out.println("Ligando o projetor");
    }

    // Desligando Projetor
    @Override
    public void desligar() {
        this.ligado = false;
        System.out.println("Desligando projetor " + getIdentificacao() + " desligou o vídeo.");
    }
    
    // Execultando as função
    @Override
    public void executarFuncao() {
        if (ligado) System.out.println("Iniciando filme na parede");
    }
}

// Classe Principal
public class Main {
    public static void main(String[] args) {
        // Criar uma lista polimórfica de dispositivos
        List<Dispositivo> meusDispositivos = new ArrayList<>();
        
        meusDispositivos.add(new Televisao("Samsung", "Smart TV 55\""));
        meusDispositivos.add(new Computador("Dell", "XPS 15"));
        meusDispositivos.add(new Celular("Apple", "iPhone 15"));
        meusDispositivos.add(new Console("Sony", "PlayStation 5"));
        meusDispositivos.add(new CaixaSom("JBL", "Flip 6"));
        // Ptojetot
        meusDispositivos.add(new Projetor("LG", "Intelbras"));

        System.out.println("--- LIGANDO TODOS OS DISPOSITIVOS ---");
        for (Dispositivo d : meusDispositivos) {
            d.ligar(); // Ligar todos os dispositivos
        }

        System.out.println("\n--- EXECUTANDO FUNÇÕES ESPECÍFICAS ---");
        for (Dispositivo d : meusDispositivos) {
            d.executarFuncao(); // Executar suas funções específicas
        }

        System.out.println("\n--- DESLIGANDO TODOS OS DISPOSITIVOS ---");
        for (Dispositivo d : meusDispositivos) {
            d.desligar(); // Desligar todos os dispositivos
        }
    }
}