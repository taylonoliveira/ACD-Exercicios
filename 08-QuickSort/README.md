# QuickSort com mediana de três

## O que foi pedido

Escolhe o pivô como a mediana do primeiro, central e último elemento do subvetor.

## Como funciona

Move a mediana para a última posição e mantém o particionamento de Lomuto apresentado no enunciado. Muitas chaves iguais ainda podem causar partições desequilibradas.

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
