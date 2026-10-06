### Parte A (Discursiva):

O encapsulamento é o princípio de ocultar os detalhes internos de implementação de uma classe, protegendo o estado do objeto contra modificações diretas indevidas e expondo apenas uma interface segura de interação (como métodos getters e setters).
+ private: Visibilidade restrita exclusivamente à própria classe onde o membro foi declarado. Nenhuma outra classe tem acesso direto.

+ protected: Visível para a própria classe, para outras classes dentro do mesmo pacote (package) e para subclasses (mesmo que estejam em pacotes diferentes).

+ public: Visibilidade total; o membro pode ser acessado por qualquer classe em qualquer pacote do projeto.