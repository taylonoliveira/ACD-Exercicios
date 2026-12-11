# Sammy’s Seashore Supplies

## O que foi pedido

Registra aluguel de oito tipos de equipamento, calcula tarifas, atribui contratos únicos na sessão e trata entradas inválidas.

## Como funciona

Mantém os nomes principais do UML: Equipment, EquipmentWithLesson, EquipmentWithoutLesson, EquipmentAndValues, Lesson, Rental, Rentals, Rentables, Constants e InvalidEquipmentException. A tarifa por hora é proporcional aos minutos (hipótese adotada); aula opcional custa $20. Interface textual e histórico em memória: GUI e persistência em arquivo são desafios opcionais não implementados.

## Relações entre as classes

Diagrama simplificado da implementação:

```mermaid
classDiagram
Equipment <|-- EquipmentWithLesson
Equipment <|-- EquipmentWithoutLesson
Equipment --> EquipmentAndValues
EquipmentWithLesson o-- Lesson
Rental --> Equipment
Rentals o-- Rental
Rentables <|.. Rentals
SammysAPP --> Rentables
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
Discente: Taylon Pinto de Oliveira. Implementação inicial desenvolvida com assistência de IA; consulte a declaração a revisar na raiz.
