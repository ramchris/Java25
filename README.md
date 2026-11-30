# Java25
My learnings with Java 25 features with examples

## Requirements
- JDK 25
- Maven 3.9+

## Build & run
```bash
mvn test                 # run tests
mvn compile exec:java    # run all examples
java scripts/CompactSourceFile.java   # JEP 512 compact source file
```

## Examples
| Feature | JEP | File |
|---|---|---|
| Module import declarations | 511 | `ModuleImportExample.java` |
| Compact source files & instance main | 512 | `scripts/CompactSourceFile.java` |
| Flexible constructor bodies | 513 | `FlexibleConstructorBodies.java` |
| Scoped values | 506 | `ScopedValuesExample.java` |
