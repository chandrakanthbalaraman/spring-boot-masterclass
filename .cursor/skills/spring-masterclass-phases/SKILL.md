---
name: spring-masterclass-phases
description: >-
  Applies the spring-boot-masterclass phase layout and coding standards
  established by phase-01-spring-ecosystem. Use when creating or editing a
  phase module, lesson package, controller, service, repository, DTO, exception,
  test, pom.xml, application.yml, or README in this repository, or when the
  user asks to follow the phase structure or standards.
---

# Spring masterclass phase standards

Baseline taken from `phase-01-spring-ecosystem`. Later phases extend this file under [Phase notes](#phase-notes). Do not invent a second layout.

## Repo shape

- One phase is the working application at a time. Lessons are packages inside that application (`dev.learning.spring.phase02.l23_injection`), not extra Boot apps.
- Phase directory: `phase-NN-kebab-name` (`phase-01-spring-ecosystem`). `NN` is zero-padded.
- A phase may exist as a README placeholder before it has an application. Do not generate the Boot app until that phase is the one being built.
- Do not add or edit code under directories listed in `.cursorignore`. Those folders are also hidden in `.vscode/settings.json` (`files.exclude` and `search.exclude`). When a phase becomes active, remove it from both files.
- Shared local infrastructure stays at `infra/docker-compose.yml`. Do not add a phase-local Compose file unless that phase's lesson requires it.
- Root `pom.xml` is an aggregator (`packaging` `pom`, groupId `dev.learning.spring`). It does not parent Spring Boot and does not manage the Boot version. List a phase in `<modules>` only after that phase has its own `pom.xml`.

## Phase module

Copy the shape of `phase-01-spring-ecosystem`. Each phase keeps its own `spring-boot-starter-parent`.

```
phase-NN-kebab-name/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitattributes          # /mvnw text eol=lf, *.cmd text eol=crlf
├── .mvn/wrapper/
├── README.md
└── src/
    ├── main/java/dev/learning/spring/phaseNN/
    │   ├── PhaseNNApplication.java
    │   ├── controller/
    │   ├── service/            # interface only, no stereotype
    │   ├── service/impl/       # @Service
    │   ├── repository/         # @Repository class until a later phase says otherwise
    │   ├── dto/                # records
    │   └── exception/
    ├── main/resources/application.yml
    └── test/java/dev/learning/spring/phaseNN/
        └── PhaseNNApplicationTests.java
```

`pom.xml`:

- Parent: `org.springframework.boot:spring-boot-starter-parent:4.2.0` with empty `relativePath`.
- `groupId` `dev.learning.spring`. `artifactId` and `<name>` match the directory. `version` `0.0.1-SNAPSHOT`.
- `<description>` matches the phase README title.
- `<java.version>21</java.version>`.
- `spring-boot-maven-plugin` with no extra configuration.
- Start from `spring-boot-starter`, `spring-boot-starter-web`, `spring-boot-starter-actuator`, and `spring-boot-starter-test` (`test` scope). Add a starter only when the current phase's lesson needs it. Do not add JPA, Security, or other later-phase starters early.
- Ship the Maven Wrapper (`mvnw`, `mvnw.cmd`, `.mvn/wrapper`). Run the phase with `./mvnw` from that directory.

Application class: `PhaseNNApplication`, `@SpringBootApplication`, `SpringApplication.run`. Package `dev.learning.spring.phaseNN` so component scanning covers the phase tree.

## README

```markdown
# Phase N — Title

## Goals

- ...

## Lessons

- ...
```

State in Lessons or a short note that lesson code lives in packages under `dev.learning.spring.phaseNN`, not in separate apps. Keep the root `README.md` status table in sync when a phase changes status.

## Configuration

`src/main/resources/application.yml` only. No `application.properties`.

```yaml
spring:
  application:
    name: PhaseNN

server:
  port: 8080

management:
  endpoints:
    web:
      exposure:
        include: health, info
  endpoint:
    health:
      show-details: always
```

`PhaseNN` matches the phase number (`Phase01`). Expose only `health` and `info` unless the phase lesson is about Actuator.

## Java standards

Match `phase-01-spring-ecosystem` order API.

- Constructor injection. Dependencies are `private final` and assigned in the constructor. No field or setter `@Autowired`.
- Controller depends on the service **interface**, never on `service.impl`.
- Service interface lives in `service` and has no Spring stereotype. Implementation lives in `service.impl`, is named `…Impl`, and carries `@Service`.
- Repository is a concrete `@Repository` class in `repository` until a phase note says to use Spring Data interfaces.
- DTOs are records in `dto`. Money is `BigDecimal`. Timestamps are `LocalDateTime`. Identifiers are `String`. The service assigns `UUID.randomUUID().toString()` on create. Because records are immutable, updates construct a new record.
- Not-found types live in `exception`, extend `RuntimeException`, and use `@ResponseStatus(HttpStatus.NOT_FOUND)` with a message that includes the id.
- Controllers are `@RestController` with a class-level `@RequestMapping`. Return `ResponseEntity`. Reads and writes use `ResponseEntity.ok(...)`. Delete calls the service, then `ResponseEntity.noContent().build()`.
- Until a phase note introduces a separate request type, the controller accepts the same record the service uses.
- Imports stay at the top of the file, grouped as `java.*`, then third-party, then `dev.learning.spring`. No inline imports.
- New classes under `controller`, `service`, `repository`, `dto`, and `exception` use 4-space indentation, as in the order API. Leave the generated application class and `contextLoads` test alone unless you are already editing them.
- Do not add a Javadoc that only repeats the type name.

## Tests

One smoke test per phase: `@SpringBootTest` on `PhaseNNApplicationTests` with `contextLoads()`. Use `spring-boot-starter-test`. Add slice or unit tests when the lesson is about testing, not by default.

## New phase checklist

- [ ] Directory `phase-NN-kebab-name` copied from the phase-01 shape
- [ ] Own `spring-boot-starter-parent` 4.2.0, Java 21, wrapper, `.gitattributes`
- [ ] Package `dev.learning.spring.phaseNN` and `PhaseNNApplication`
- [ ] `application.yml` name, port 8080, actuator `health` and `info`
- [ ] README Goals and Lessons
- [ ] `PhaseNNApplicationTests.contextLoads`
- [ ] Root `<modules>` entry only after `pom.xml` exists
- [ ] Removed from `.cursorignore` and `.vscode/settings.json` excludes when it is the active phase
- [ ] Root README status table updated

## Phase notes

When a later phase changes a rule above, add a subsection here and name the phase. Code follows the latest note. Do not silently diverge.

### Phase 1 — Introduction to the Spring ecosystem

Reference module: `phase-01-spring-ecosystem`. Package `dev.learning.spring.phase01`.

- Sample aggregate is `Order` (`id`, `name`, `description`, `price`, `createdAt`, `updatedAt`).
- `OrderRepository` stores an in-memory `ArrayList`. No database mapping in this phase.
- `OrderNotFoundException` is the not-found type.
- HTTP base path is `/orders`.
