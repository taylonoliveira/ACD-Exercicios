# ACD — Exercícios em Java

Engenharia de Computação — Universidade Federal do Pampa, Campus Bagé.

Disciplina: Algoritmos e Classificação de Dados (BA001710), 2026/2.
Discente: Taylon Pinto de Oliveira.

Exercícios de programação orientada a objetos e algoritmos de ordenação, organizados individualmente. Implementações iniciais assistidas por IA; ver [declaração de uso de IA](DECLARACAO_IA.md).

## Exercícios

| Pasta | Atividade | Descrição |
|---|---|---|
| [01-Lampada](01-Lampada/) | Lâmpada, interruptor e bateria | Simula um interruptor que liga e desliga lâmpadas, consumindo a carga de uma bateria. Trabalha classes, objetos e associação. |
| [02-Heranca](02-Heranca/) | Hierarquia de veículos | Modela veículos, caminhões e veículos off-road utilizando herança, construtores e encapsulamento. |
| [03-Supermercado](03-Supermercado/) | Supermercado | Permite criar pedidos, calcular o valor total, controlar o estoque e registrar a forma de pagamento. |
| [04-Expressoes](04-Expressoes/) | Expressões aritméticas compostas | Representa e calcula expressões matemáticas compostas por números e operações, utilizando classes abstratas, polimorfismo e recursão. |
| [06-ShakeSort](06-ShakeSort/) | ShakeSort | Ordena um vetor com varreduras alternadas de ida e volta, levando os maiores elementos ao fim e os menores ao início. |
| [07-HeapSort](07-HeapSort/) | HeapSort iterativo | Ordena um vetor utilizando um max-heap, com a operação de maximização implementada por um laço em vez de recursão. |
| [08-QuickSort](08-QuickSort/) | QuickSort com mediana de três | Ordena um vetor escolhendo o pivô pela mediana entre o primeiro, o central e o último elemento do subvetor. |
| [09-BucketSort](09-BucketSort/) | BucketSort para inteiros | Distribui números inteiros em baldes, ordena cada lista com InsertionSort e reúne os elementos em ordem. |
| [10-OrdenacaoHibrida](10-OrdenacaoHibrida/) | QuickSort híbrido com InsertionSort | Combina QuickSort para subvetores maiores com InsertionSort para subvetores de até 16 elementos. |

## Executar um exercício

Requisitos: JDK 8 ou superior, com `javac` e `java` no PATH. Não usa Maven, Gradle ou bibliotecas externas.

Cada pasta é independente e tem sua própria classe `Main`. Abra o terminal na raiz:

```sh
cd 01-Lampada
javac -encoding UTF-8 Main.java
java Main
```

No exercício 03, o `Main` abre um menu; o `Teste` roda verificações automáticas (`javac -encoding UTF-8 Teste.java` e `java Teste`). Os outros exercícios demonstram e testam diretamente no `Main`.

Compile e execute cada exercício dentro de sua própria pasta para evitar conflitos entre as classes `Main`. Os arquivos compilados são ignorados pelo Git.

## Observações

- Enunciados e UML do professor são a referência. Os READMEs individuais registram as decisões onde o enunciado não detalha o comportamento.
- A ordenação híbrida usa limite 16, justificado de forma qualitativa; não se afirma que é o limite ótimo.
- Os trabalhos TP1, TP2 e TP3 não estão incluídos neste pacote de exercícios.
- Validação local em Linux com JDK 21.
