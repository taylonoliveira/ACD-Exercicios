# Hierarquia de veículos

## O que foi pedido

Implementa a hierarquia Vehicle, Truck e OffRoad, com construtores, atributos privados e getters/setters.

## Como funciona

Truck acrescenta cargoCap; OffRoad acrescenta groundClearance. Main usa referências Vehicle para mostrar o polimorfismo de toString.

## Relações entre as classes

Diagrama simplificado da implementação:

```mermaid
classDiagram
Vehicle <|-- Truck
Vehicle <|-- OffRoad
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
