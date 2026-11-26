# AGENTS.md

Engineering standards for coding agents working on this **Java 25 + Spring Boot 4 + Spring Modulith** service.

## Tech Stack
- **Java 25** & **Spring Boot 4.2.0** (Maven Wrapper `./mvnw`, Virtual Threads enabled)
- **Spring Modulith 2.2.0** (vertical module boundaries verified at test time)
- **Lombok** (`@RequiredArgsConstructor`, `@Getter`), **JSpecify** (`@NullMarked`, `@Nullable`)
- **Checkstyle**, **OpenRewrite**, **ArchUnit**

## Build & Verification Commands
Always run with JDK 25:
```bash
# Auto-clean imports, format, and apply OpenRewrite modernization
./mvnw test-compile rewrite:run

# Full verification: unit/@WebMvcTest/Modulith/ArchUnit tests, Checkstyle, and rewrite:dryRun
./mvnw verify
```
`./mvnw verify` fails if any test, Modulith boundary check, ArchUnit rule, Checkstyle rule, or OpenRewrite `dryRun` check fails.

## Module Architecture (Spring Modulith)
Organize features into vertical modules under the root application package (`io.fmalhe.app`):
- `<module>` (root): **Public API only** — facades, self-validating value objects, DTOs/request/response models, domain events.
- `<module>.web`: REST controllers (encapsulated from other modules).
- `<module>.internal`: Services, repositories, and implementation details (encapsulated from other modules).

Modules may only depend on another module's root package (enforced by `ModulithArchitectureTest`).

## Coding Conventions (Enforced by ArchUnit, Checkstyle & OpenRewrite)
- **Value Objects & Validation:**
  - Prefer self-validating `record` value objects (e.g., `record SampleId(@JsonValue long value)` with compact-constructor validation and `valueOf(String)` for path/query binding) over raw primitives on API/controller boundaries.
  - Use Jakarta Bean Validation (`@Valid`) on composite controller request DTOs.
- **No `Optional` on Fields, Records, or Controller Parameters:**
  - Never use `Optional` as a field or Java `record` component (`CodingRulesTest`).
  - Never use `Optional` as a `@RestController` method parameter (`CodingRulesTest`).
  - For optional headers/request context, use a Spring `HandlerMethodArgumentResolver`.
  - For types with optional properties, use an immutable `final` class with `@Getter` + `@RequiredArgsConstructor`, a private `@Nullable` field, and a public `Optional<T>` getter.
  - Never call `Optional.get()` (`CodingRulesTest`); use `orElse`, `orElseGet`, `orElseThrow`, `map`, or `ifPresent`.
- **Binary / Media HTTP Responses:** Return `ResponseEntity<Resource>` (e.g., `ByteArrayResource`, `InputStreamResource`) instead of raw `byte[]`.
- **Lombok & Jackson:** Use `@RequiredArgsConstructor` and `@Getter` with `lombok.config` (`lombok.anyConstructor.addConstructorProperties = true`) so Jackson binds immutable classes without boilerplate `@JsonCreator` / `@JsonProperty` annotations.
- **Modern Java & Nullability:** Annotate types/packages with JSpecify `@NullMarked` (and `@Nullable` only where null is permitted), use Java `record`s for non-nullable DTOs/value objects, and use `var` for obvious local variable types.
- **Imports & Style:** No star imports (`*`), no unused or redundant imports (enforced by `checkstyle.xml` and OpenRewrite `io.fmalhe.NoStarImports`).
