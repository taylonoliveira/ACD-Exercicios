# Supermercado

## O que foi pedido

Cria pedidos pelo menu, calcula o total e registra o pagamento em dinheiro, cheque ou cartão.

## Como funciona

Pedido contém itens e um cliente; Item referencia Produto. O estoque baixa no pagamento, não na criação do pedido. O menu mantém um pedido pendente por vez. Preços e estoque iniciais são exemplos escolhidos para demonstrar a aplicação. CPF é texto, sem validação de dígitos.

## Relações entre as classes

Diagrama simplificado da implementação:

```mermaid
classDiagram
Pedido "1" o-- "1..*" Item
Item "*" --> "1" Produto
Pedido --> Cliente
Produto --> Descricao
Pedido --> TipoPagamento
```

## Como executar

No terminal, dentro desta pasta:

```sh
javac -encoding UTF-8 Main.java Teste.java
java Main
```

Para executar os testes sem precisar digitar dados no menu:

```sh
java Teste
```

## Créditos

Enunciado: disciplina de Algoritmos e Classificação de Dados (UNIPAMPA).
Discente: Taylon Pinto de Oliveira. Implementação inicial desenvolvida com assistência de IA; consulte a declaração de uso de IA na raiz.
