# ACD — Exercícios em Java

Engenharia de Computação — Universidade Federal do Pampa, Campus Bagé.

Disciplina: Algoritmos e Classificação de Dados (BA001710), 2026/2.
Discente: Taylon Pinto de Oliveira.

Exercícios de programação orientada a objetos e algoritmos de ordenação, organizados individualmente. Implementações iniciais assistidas por IA; ver [declaração a revisar](DECLARACAO_IA.md).

## Exercícios

| Pasta | Atividade |
|---|---|
| [01-Lampada](01-Lampada/) | Lâmpada, interruptor e bateria |
| [02-Heranca](02-Heranca/) | Hierarquia de veículos |
| [03-Supermercado](03-Supermercado/) | Supermercado |
| [04-Expressoes](04-Expressoes/) | Expressões aritméticas compostas |
| [05-SammysApp](05-SammysApp/) | Sammy’s Seashore Supplies |
| [06-ShakeSort](06-ShakeSort/) | ShakeSort |
| [07-HeapSort](07-HeapSort/) | HeapSort iterativo |
| [08-QuickSort](08-QuickSort/) | QuickSort com mediana de três |
| [09-BucketSort](09-BucketSort/) | BucketSort para inteiros |
| [10-OrdenacaoHibrida](10-OrdenacaoHibrida/) | QuickSort híbrido com InsertionSort |

## Executar um exercício

Requisitos: JDK 8 ou superior, com `javac` e `java` no PATH. Não usa Maven, Gradle ou bibliotecas externas.

Cada pasta é independente e tem sua própria classe `Main`. Abra o terminal na raiz:

```sh
cd 01-Lampada
javac -encoding UTF-8 Main.java
java Main
```

Nos exercícios 03 e 05, o `Main` abre um menu; o `Teste` roda verificações automáticas (`javac -encoding UTF-8 Teste.java` e `java Teste`). Os outros exercícios demonstram e testam diretamente no `Main`.

## Testar tudo

Windows / PowerShell:

```powershell
powershell -ExecutionPolicy Bypass -File .\testar.ps1
```

Linux:

```sh
sh testar.sh
```

Cada pasta é compilada separadamente para evitar conflitos entre as classes `Main`. Os arquivos compilados são ignorados pelo Git.

## Observações

- Enunciados e UML do professor são a referência. Os READMEs individuais registram as decisões onde o enunciado não detalha o comportamento.
- Sammy's App: terminal e histórico em memória; os desafios opcionais de interface gráfica e persistência não foram incluídos.
- A ordenação híbrida usa limite 16, justificado de forma qualitativa; não se afirma que é o limite ótimo.
- Os trabalhos TP1, TP2 e TP3 não estão incluídos neste pacote de exercícios.
- Validação local em Linux com JDK 21; scripts Windows não executados neste ambiente.
