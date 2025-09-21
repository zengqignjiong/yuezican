Quick notes:

- MyBatis mapper XML placed under `src/main/resources/mapper/*.xml`.
- Java domain classes under `com.beautimix.yuezican.domain`.
- Mapper interfaces under `com.beautimix.yuezican.mapper` and annotated with `@Mapper` or registered via MapperScanner.

To run:
1. Ensure MySQL is running and `application.properties` datasource values are correct.
2. Build the project: `./gradlew build`.
3. Run: `./gradlew bootRun`.

