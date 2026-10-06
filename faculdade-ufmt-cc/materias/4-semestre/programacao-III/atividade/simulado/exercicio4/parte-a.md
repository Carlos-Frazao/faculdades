### Parte A (Discursiva):

Java não suporta herança múltipla direta entre classes para evitar ambiguidades estruturais e de estado, sendo a principal delas o Problema do Diamante (quando uma classe herda de duas superclasses que possuem implementações conflitantes de um mesmo método ou atributo, gerando ambiguidade sobre qual versão a subclasse deve herdar).
O uso de interfaces resolve essa limitação permitindo que uma classe implemente múltiplos contratos de comportamento (implements A, B, C) sem herdar estado (atributos de instância) conflitante. Isso garante o desacoplamento porque o código cliente passa a depender apenas das abstrações (o que o objeto faz) e não da implementação concreta (como ele faz).

