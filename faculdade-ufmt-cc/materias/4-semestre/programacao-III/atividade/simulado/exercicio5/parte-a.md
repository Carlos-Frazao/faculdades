### Parte A (Discursiva):

Na linguagem Java, todas as exceções e erros herdam da superclasse raiz Throwable, que se divide em dois ramos principais:

+ Error: Representa falhas graves e geralmente irrecuperáveis na própria JVM ou no ambiente de execução (ex: OutOfMemoryError, StackOverflowError). Não devem ser tratadas pelo código da aplicação.
+ Exception: Representa condições anormais que a aplicação pode capturar e tratar. Subdivide-se em:
    + Checked Exceptions (subclasses diretas de Exception, exceto RuntimeException): O compilador obriga que sejam tratadas com try-catch ou declaradas na assinatura do método com throws (ex: IOException, SQLException).
    + Unchecked Exceptions (subclasses de RuntimeException): Decorrem geralmente de falhas de lógica de programação (ex: NullPointerException, IllegalArgumentException, ArithmeticException). O compilador não obriga o tratamento explícito.
+ Papel da cláusula finally: Define um bloco de código que será executado sempre ao final da estrutura try-catch, independentemente de uma exceção ter sido lançada ou não. É utilizado fundamentalmente para liberação de recursos (como fechar conexões de banco de dados, arquivos ou sockets).