# Study on Data Structures

Repositório de estudos sobre estruturas de dados em Java. Cada pacote contém uma implementação/demonstração prática de uma estrutura, com anotações explicando seu funcionamento, características e principais operações.

## Estruturas estudadas

| Pacote | Estrutura | Conteúdo |
|---|---|---|
| [`array`](src/array/Main.java) | Array | Tamanho fixo, acesso por índice, armazenamento contíguo em memória |
| [`linkedList`](src/linkedList/Main.java) | Linked List | Nós encadeados, estrutura dinâmica, operações de inserção/remoção |
| [`queue`](src/queue/Main.java) | Queue | Princípio FIFO, diferenças entre `offer`/`add` e `poll`/`remove`/`peek`/`element` |
| [`hashmap`](src/hashmap/Main.java) | HashMap | Pares chave-valor, função hash, load factor e resolução de colisões |

## Como rodar

Cada pacote possui uma classe `Main` executável de forma independente. Para rodar um exemplo:

```bash
javac -d out src/<pacote>/Main.java
java -cp out <pacote>.Main
```

Ou execute diretamente pela IDE (o projeto está configurado como projeto IntelliJ IDEA).

## Objetivo

Servir como material de consulta rápida e prática para revisar conceitos fundamentais de estruturas de dados, com foco nas características, trade-offs e API de cada uma no Java.