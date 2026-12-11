# QuickSort híbrido com InsertionSort

## O que foi pedido

Usa QuickSort nos subvetores maiores e InsertionSort nos pequenos.

## Como funciona

Limite inicial escolhido: 16 elementos. Evita chamadas recursivas nos trechos pequenos, onde o InsertionSort tende a ter baixo custo constante. É uma justificativa qualitativa, não um ótimo medido; a partição original com último pivô ainda tem pior caso quadrático.

## Como executar

No terminal, dentro desta pasta:

```sh
javac -encoding UTF-8 Main.java
java Main
```

O Main mostra um exemplo e verifica 31 vetores, usando Arrays.sort somente como referência de teste. Inclui vetores vazios, unitários, crescentes, decrescentes, aleatórios, com repetição, negativos e extremos de int.

## Créditos

Enunciado: disciplina de Algoritmos e Classificação de Dados (UNIPAMPA).
Discente: Taylon Pinto de Oliveira. Implementação inicial desenvolvida com assistência de IA; consulte a declaração de uso de IA na raiz.
