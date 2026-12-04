# Guia de Apresentação — Batalha Naval (Programação III)

Este guia resume toda a estrutura do projeto, o que cada arquivo faz e como realizar modificações rápidas durante a apresentação para a professora.

---

## 1. Visão Geral e Arquitetura (MVC)

O projeto foi estruturado seguindo o padrão **MVC (Model-View-Controller)**, separando a lógica do jogo da interface gráfica:

*   **`model` (Modelo):** Contém todas as regras de negócio, dados, navios, tabuleiro, jogadores e exceções. Não sabe nada sobre janelas ou botões.
*   **`controle` (Controle):** Faz a ponte e gerencia o estado da partida (`Partida.java`), unindo os jogadores.
*   **`visao` (Visão):** Toda a interface gráfica feita em **Java Swing** (`JFrame`, `JPanel`, `JButton`, `JLabel`, `JOptionPane`).

---

## 2. Explicação Arquivo por Arquivo

### Raiz (`src/`)
*   **`Main.java`:** É o ponto de entrada do programa. Usa `SwingUtilities.invokeLater(...)` (boa prática do Swing para rodar a interface na *Event Dispatch Thread*) e abre a `TelaPosicionamento`.

---

### Pacote `model.enums`
Enums são usados para evitar "números mágicos" ou Strings soltas, deixando o código mais seguro e legível:
*   **`EstadoCelula.java`:** Define o que existe em cada quadrado do tabuleiro (ex: `AGUA`, `NAVIO`, `TIRO_AGUA`, `TIRO_NAVIO`).
*   **`Orientacao.java`:** Define a direção do navio: `HORIZONTAL` ou `VERTICAL`.
*   **`ResultadoTiro.java`:** Define o retorno de um ataque: `AGUA`, `ACERTO` ou `AFUNDOU`.

---

### Pacote `model.excecoes`
Exceções personalizadas (herdam de `Exception`) para tratar erros das regras do jogo com `try-catch`:
*   **`PosicaoInvalidaException.java`:** Lançada quando o jogador tenta colocar um navio fora dos limites do tabuleiro ($10 \times 10$) ou em cima de outro navio.
*   **`TiroRepetidoException.java`:** Lançada quando alguém tenta atirar em uma célula que já foi atingida antes. (O computador usa isso dentro de um `while` para sortear outro lugar automaticamente).

---

### Pacote `model.navios`
Aqui aplicamos **Herança** e **Abstração**:
*   **`Navio.java` (Classe Abstrata):** Define o que todo navio tem em comum: `nome`, `tamanho` e contador de `acertos` (ou vida). Tem métodos para registrar um acerto e verificar se `estaAfundado()`.
*   **Subclasses (`PortaAvioes`, `Encouracado`, `Cruzador`, `Submarino`):** Herdam de `Navio` (`extends Navio`) e apenas chamam o construtor da classe mãe (`super(...)`) passando o nome e o tamanho específico de cada um:
    *   `PortaAvioes`: tamanho 5
    *   `Encouracado`: tamanho 4
    *   `Cruzador`: tamanho 3
    *   `Submarino`: tamanho 2

---

### Pacote `model.tabuleiro`
*   **`Posicao.java`:** Classe simples que guarda uma coordenada (`linha` e `coluna`).
*   **`Celula.java`:** Representa um único quadrado do grid. Guarda o `EstadoCelula`, uma referência para o `Navio` (se houver um ali, senão é `null`) e se já foi atingida.
*   **`Tabuleiro.java`:** Contém a matriz `Celula[10][10]`. É o coração das regras:
    *   `posicionarNavio(...)`: Valida se cabe no mapa e se não sobrepõe outro navio. Se der erro, lança `PosicaoInvalidaException`.
    *   `receberTiro(Posicao)`: Verifica se já houve tiro ali (lança `TiroRepetidoException`), atualiza o estado da célula e retorna `AGUA`, `ACERTO` ou `AFUNDOU`.

---

### Pacote `model.jogador`
Aqui aplicamos **Herança** e **Polimorfismo**:
*   **`Jogador.java` (Classe Abstrata):** Guarda o `nome` e o `Tabuleiro` (`meuTabuleiro`).
    *   Possui o método abstrato `escolherAlvo()`.
    *   Possui o método `posicionarFrotaAleatoria()`, que fica na classe mãe justamente para **evitar código duplicado**, já que tanto o Humano (botão Embaralhar) quanto o Computador precisam dele.
*   **`JogadorHumano.java`:** Herda de `Jogador`. Representa você jogando.
*   **`JogadorComputador.java`:** Herda de `Jogador`. Sobrescreve (`@Override`) o método `escolherAlvo()` usando `java.util.Random` para sortear linhas e colunas de 0 a 9.

---

### Pacote `controle`
*   **`Partida.java`:** Instancia e guarda o `JogadorHumano` e o `JogadorComputador`, centralizando o acesso aos dois jogadores para as telas.

---

### Pacote `visao`
*   **`BotaoCelula.java`:** Herda de `JButton` (`extends JButton`). Foi criada para que cada botão da tela saiba exatamente qual é a sua `linha` e `coluna` na matriz quando for clicado.
*   **`TelaPosicionamento.java`:** Primeira tela do jogo.
    *   Permite posicionar navios manualmente (*Point and Click*: seleciona o navio na direita, escolhe Horizontal/Vertical e clica no grid).
    *   Possui o botão **Embaralhar Tudo** (usa `posicionarFrotaAleatoria()`).
    *   Ao clicar em **Jogar**, passa o objeto `Partida` já montado para a `TelaJogo` e fecha a si mesma com `this.dispose()`.
*   **`TelaJogo.java`:** Tela de combate.
    *   Recebe a `Partida` pronta no construtor.
    *   Mostra o **Placar** no topo (`BorderLayout.NORTH`) e os **dois tabuleiros** no centro (`GridLayout(1, 2)`).
    *   `atirarNoComputador(...)`: Processa seu clique, pinta de vermelho (acerto), preto (afundou) ou coloca um **"X"** (água), atualiza o placar e chama o turno do PC.
    *   `turnoDoComputador()`: Usa um `while` com `try-catch` (`TiroRepetidoException`) para o PC atirar no seu tabuleiro.
    *   `verificarFimDeJogo()`: Checa se algum lado chegou a 6 navios afundados e exibe Vitória ou Derrota.

---

## 3. Pontos de POO para Mencionar na Apresentação

Se a professora perguntar "onde você usou POO aqui?", responda direto:
1.  **Encapsulamento:** Atributos `private` ou `protected` com getters/setters e regras protegidas dentro de `Tabuleiro`.
2.  **Herança:** `Navio` -> `PortaAvioes`, `Encouracado`... | `Jogador` -> `JogadorHumano`, `JogadorComputador` | `JButton` -> `BotaoCelula` | `JFrame` -> `TelaJogo`, `TelaPosicionamento`.
3.  **Polimorfismo:** O método `escolherAlvo()` em `Jogador`, e o array `Navio[] frota` que guarda diferentes tipos de navios juntos.
4.  **Tratamento de Exceções:** `PosicaoInvalidaException` e `TiroRepetidoException` separando o erro da lógica (Model) da exibição do alerta (View com `JOptionPane`).

---

## 4. Manual de Sobrevivência: Modificações na Hora

Aqui estão as alterações mais comuns que professores costumam pedir ao vivo durante a apresentação:

### A) "Crie uma nova classe de Navio (ex: Destroyer de tamanho 1 ou 3)"
1. Crie `Destroyer.java` dentro de `model/navios`:
   ```java
   package model.navios;

   public class Destroyer extends Navio {
       public Destroyer() {
           super("Destroyer", 1); // Nome e tamanho
       }
   }
   ```
2. **Onde adicionar para ele aparecer no jogo:**
   * Em **`Jogador.java`** (no método `posicionarFrotaAleatoria`), adicione `new model.navios.Destroyer()` dentro do array `frota`.
   * Em **`TelaPosicionamento.java`**, adicione `criarBotaoNavio(painelLateral, "Destroyer (1)", new Destroyer());` e aumente a constante `TOTAL_NAVIOS` de `6` para `7` (e aumente o `GridLayout` do `painelLateral` de `9` para `10` linhas).
   * Em **`TelaJogo.java`**, aumente a constante `TOTAL_NAVIOS` de `6` para `7` (e ajuste o texto inicial das labels de `0/6` para `0/7`).

### B) "Em vez de fechar o jogo no fim, faça um botão ou opção para jogar de novo"
No método `verificarFimDeJogo()` da **`TelaJogo.java`**, troque o `System.exit(0);` por:
```java
int resposta = JOptionPane.showConfirmDialog(this, "Deseja jogar novamente?", "Fim de Jogo", JOptionPane.YES_NO_OPTION);
if (resposta == JOptionPane.YES_OPTION) {
    new TelaPosicionamento();
    this.dispose();
} else {
    System.exit(0);
}
```

### C) "Mude a cor dos acertos / navios / água"
*   **Cor dos seus navios:** Procure por `Color.GRAY` na `TelaPosicionamento.java` e na `TelaJogo.java`.
*   **Cor do tiro certo:** Procure por `Color.RED` na `TelaJogo.java`.
*   **Cor do navio afundado:** Procure por `Color.BLACK` na `TelaJogo.java`.
*   **Símbolo da água:** Procure por `botao.setText("X")` na `TelaJogo.java`.

### D) "Peça o nome do jogador antes de começar (em vez de fixo 'Elliot')"
No construtor da **`TelaPosicionamento.java`**, antes de criar `this.partida = new Partida(...)`, coloque:
```java
String nome = JOptionPane.showInputDialog(this, "Digite seu nome:");
if (nome == null || nome.trim().isEmpty()) {
    nome = "Jogador";
}
this.partida = new Partida(nome);
```
*(E lembre-se de passar esse mesmo `nome` se criar uma nova partida no método `embaralharTudo()`).*

### Modificação

