# jinsk

A Java port of Immo Landwerth's [Minsk](https://github.com/terrajobst/minsk) compiler, built one episode at a time.

## Requirements

- JDK 21
- Maven 3.9+

## Build and run

```bash
mvn package
java -jar target/jinsk-1.0-SNAPSHOT.jar
```

Run the tests with `mvn test`.

## REPL commands

- `#showTree`: turn parse-tree printing on or off
- `#cls`: clear the screen
- An empty line exits.

## Credits

Based on [Minsk](https://github.com/terrajobst/minsk) by Immo Landwerth (MIT licence).
