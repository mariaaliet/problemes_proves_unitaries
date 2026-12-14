# Problemes de proves unitàries

Solucions dels vuit problemes de proves unitàries d'Enginyeria del Programari, implementades en Java amb JUnit Jupiter.

Cada problema està organitzat en un paquet independent (`problem1` … `problem8`). El codi es troba a `src/main/java` i les proves a `src/test/java`.

## Problemes

| Problema | Descripció | Proves |
|---|---|---|
| 1 | Classe `Dictionary` | `DictionaryImplTest` |
| 2 | Classe `Merger` | `MergerTest` |
| 3 | Classe `Receipt` bàsica | `ReceiptTest` |
| 4 | Task Scheduling | `SimpleTest`, `SequentialTest`, `ParallelTest` |
| 5 | Classe `Receipt` searchable | `ReceiptTest` |
| 6 | Forest-Fire Model | `CellTest` |
| 7 | Apocalipsi (model SIR) | `CellTest` |
| 8 | Classe `Receipt` printable | `ReceiptTest`, `ReceiptPrinterImplTest` |

## Implementació i decisions

- Les proves utilitzen principalment `ArrayList`, bucles i condicions.
- Als problemes 4 a 8 s'utilitzen dobles de prova per aïllar les dependències:
  - **P4:** `FakeTask` simula les subtasques amb costos i durades definits.
  - **P5:** una base de dades simulada conté dos productes i registra les consultes.
  - **P6 i P7:** `FakeRandom` permet controlar els valors aleatoris de `Cell`.
  - **P8:** una impressora espia registra les crides i el seu ordre.
- **P1:** diccionari implementat amb dues llistes paral·leles. `getDefinitions` retorna una còpia.
- **P2:** les llistes s'uneixen, s'ordenen i s'eliminen els duplicats.
- **P7:** les cèl·lules infectades passen a `RECOVERED` quan compleixen el període de recuperació.
- **P8:** les descripcions es recuperen abans d'imprimir, evitant generar rebuts parcials.

## Execució

Requisits: Java 21 o superior i Maven.

```
mvn test
```
