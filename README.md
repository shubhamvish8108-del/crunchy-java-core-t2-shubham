# crunchy-java-core-t2-shubham

Task 2 (Crunchy Code, Java Core Developer internship): the Task 1 console
register rebuilt as objects. Behaviour is identical to Task 1.

## Features
Add, list, search, delete and summary (count, total, average, highest, lowest).

## Structure
- `Item`: domain class with private fields, getters/setters and `toString()`
- `ItemService`: holds the list of items and all the operations
- `Main`: thin entry point that handles the menu, input and printing

Class diagram: see `docs/class-diagram.md`.
Refactor notes: see `REFACTOR.md`.

## Domain
No variant digit or domain was provided on the dashboard (requested from
Crunchy Code by email, no reply yet), so the domain class is a neutral `Item`
with a name and a value. It can be renamed to the assigned domain with an IDE
rename once it is known.

## How to run
Requires JDK 21 and Maven.

```
mvn compile
java -cp target/classes com.crunchycode.Main
```

Or open the project in IntelliJ and run `Main.java`.

## Track
Core track (no interface with two implementations, no equals/hashCode).