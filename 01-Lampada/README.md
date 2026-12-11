# Lâmpada, interruptor e bateria

## O que foi pedido

Cria uma bateria de carga 100, liga e desliga a lâmpada pelo interruptor e verifica o estado.

## Como funciona

Interruptor mantém uma lista de Lampada; cada Lampada usa uma Bateria. Cada acionamento de uma lâmpada apagada consome uma unidade de carga (convenção adotada, pois o enunciado não define o consumo).

## Relações entre as classes

Diagrama simplificado da implementação:

```mermaid
classDiagram
Interruptor "1" --> "0..*" Lampada
Lampada "1" --> "1" Bateria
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
