# Expressões aritméticas compostas

## O que foi pedido

Calcula expressões usando a classe abstrata Expression e as subclasses Number, Sum, Subtraction, Multiplication e Division.

## Como funciona

Soma e multiplicação aceitam dois ou mais operandos; subtração e divisão aceitam dois, conforme as notas do UML. Todas as operações armazenam ArrayList<Expression>. A divisão por zero lança ArithmeticException.

## Relações entre as classes

Diagrama simplificado da implementação:

```mermaid
classDiagram
Expression <|-- Number
Expression <|-- Sum
Expression <|-- Subtraction
Expression <|-- Multiplication
Expression <|-- Division
Sum o-- Expression
Subtraction o-- Expression
Multiplication o-- Expression
Division o-- Expression
```

## Como executar

No terminal, dentro desta pasta:

```sh
javac -encoding UTF-8 Main.java
java Main
```

O Main também confere os resultados esperados e avisa se houver falha.

## Créditos

Enunciado: disciplina de Algoritmos e Classificação de Dados (UNIPAMPA).
Discente: Taylon Pinto de Oliveira. Implementação inicial desenvolvida com assistência de IA; consulte a declaração de uso de IA na raiz.
