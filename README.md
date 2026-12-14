# Problemes de proves unitàries

Solucions de la col·lecció de problemes de proves unitàries d'Enginyeria del Programari, en Java amb JUnit Jupiter.

Cada problema és un paquet (`problem1` … `problem8`), amb el codi a `src/main/java` i les proves al mateix paquet a `src/test/java`.

## Problemes

| Problema | Paquet | Proves |
|---|---|---|
| 1. Classe `Dictionary` | `problem1` | `DictionaryImplTest` |
| 2. Classe `Merger` | `problem2` | `MergerTest` |
| 3. Classe `Receipt` bàsica | `problem3` | `ReceiptTest` |
| 4. Task Scheduling | `problem4` | `SimpleTest`, `SequentialTest`, `ParallelTest` |
| 5. Classe `Receipt` searchable | `problem5` | `ReceiptTest` |
| 6. Forest-Fire Model | `problem6` | `CellTest` |
| 7. Apocalipsi (model SIR) | `problem7` | `CellTest` |
| 8. Classe `Receipt` printable | `problem8` | `ReceiptTest`, `ReceiptPrinterImplTest` |

## Com estan fetes les proves

El codi només fa servir llistes (`ArrayList`), bucles i condicions, i cada test crea els seus objectes o els prepara en un `@BeforeEach`.

Als problemes 4 a 8 la classe provada rep dobles en lloc de les seves dependències:

- Problema 4: les subtasques són `FakeTask`, que retorna el cost i la durada que se li donen. Un sol test fa servir les classes reals niades.
- Problema 5: la base de dades es passa al constructor de `Receipt`. El doble només coneix dos productes i compta quantes vegades el consulten.
- Problemes 6 i 7: `Cell` rep un `java.util.Random` pel constructor, i als tests s'hi passa `FakeRandom`, una subclasse de `Random` amb `nextDouble()` sobreescrit perquè retorni el número que vol el test. Amb 0.0 passa tot el que depèn de l'atzar, amb 0.99 no passa res.
- Problema 8: la base de dades i la impressora es passen al constructor. La impressora és un espia que apunta cada crida que rep, en ordre, i el test compara aquesta llista.

## Decisions

- Problema 1: les paraules i les definicions es guarden en dues llistes paral·leles. L'altra excepció que convé tenir és una per a paraules o definicions buides o `null`, i s'ha fet amb `IllegalArgumentException`, que no cal declarar a la interfície. `getDefinitions` retorna una llista nova cada cop, així que canviar-la no canvia el diccionari.
- Problema 2: s'ajunten les dues llistes, s'ordenen amb `Collections.sort` i es treuen els repetits, que queden un al costat de l'altre.
- Problema 7: una cel·la infectada compta enrere els dies que li queden i passa a RECOVERED al cap de `RECOVERP` passos.
- Problema 8: el preu de cada línia es guarda en afegir-la, i la descripció es llegeix de la base de dades en imprimir. Abans d'imprimir res es busquen totes les descripcions, així que si en falta alguna no s'imprimeix el rebut a mitges.

## Com executar les proves

Cal Java 21 o més nou i Maven.

```
mvn test
```
