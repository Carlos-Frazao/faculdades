### Parte A (Discursiva):

+ Sobrecarga (Overloading): Ocorre na mesma classe (ou relação de herança) quando múltiplos métodos possuem o mesmo nome, mas assinaturas diferentes (quantidade, tipos ou ordem dos parâmetros distintos). É resolvida em tempo de compilação (polimorfismo estático).

+ Sobrescrita (Overriding): Ocorre quando uma subclasse redefine um método herdado da superclasse mantendo exatamente o mesmo nome, tipo de retorno e lista de parâmetros. É resolvida em tempo de execução (polimorfismo dinâmico).

+ Polimorfismo: Permite que uma referência do tipo da superclasse aponte para objetos de qualquer uma de suas subclasses. Ao invocar um método sobrescrito através dessa referência genérica, a JVM identifica dinamicamente em tempo de execução (late binding) qual é a classe real do objeto instanciado na memória e executa a versão específica daquele método.