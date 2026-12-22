---
name: spring-masterclass-phases
description: >-
  Applies the spring-boot-masterclass phase layout and coding standards from
  phase-01-spring-ecosystem and phase-02-core-ioc-di. Use when creating or
  editing a phase module, package, controller, service, repository, entity,
  DTO, enum, exception, event, aspect, config, test, pom.xml, application.yml,
  or README in this repository, or when the user asks to follow the phase
  structure or standards.
---

# Spring masterclass phase standards

Baseline started in `phase-01-spring-ecosystem`. `phase-02-core-ioc-di` extends the layout and coding rules under [Phase notes](#phase-notes). Later phases extend this file the same way. Do not invent a second layout. Code follows the latest phase note.

## Repo shape

- One phase is the working application at a time. Lesson and concern code lives in packages under that application (`dev.learning.spring.phaseNN.…`), not in extra Boot apps.
- Phase directory: `phase-NN-kebab-name` (`phase-01-spring-ecosystem`, `phase-02-core-ioc-di`). `NN` is zero-padded.
- A phase may exist as a README placeholder before it has an application. Do not generate the Boot app until that phase is the one being built.
- Do not add or edit code under directories listed in `.cursorignore`. Those folders are also hidden in `.vscode/settings.json` (`files.exclude` and `search.exclude`). When a phase becomes active, remove it from both files.
- Shared local infrastructure stays at `infra/docker-compose.yml`. Do not add a phase-local Compose file unless that phase's lesson requires it.
- Root `pom.xml` is an aggregator (`packaging` `pom`, groupId `dev.learning.spring`). It does not parent Spring Boot and does not manage the Boot version. List a phase in `<modules>` only after that phase has its own `pom.xml`.

## Phase module

New phases copy the phase-01 skeleton, then apply every [Phase notes](#phase-notes) subsection that has shipped. Prefer the richest shipped phase as the reference when in doubt (`phase-04-mvc-rest` after phase 4 starts; `phase-02-core-ioc-di` remains the domain-layer reference).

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
    │   ├── entity/             # mutable domain models (from phase 02)
    │   ├── dto/                # request/response records
    │   ├── enums/              # domain enums (from phase 02)
    │   ├── exception/
    │   ├── util/               # response wrappers / mappers (from phase 02)
    │   ├── config/             # @Configuration when the phase needs it
    │   └── …                   # concern packages from phase notes (events, aspect, …)
    ├── main/resources/
    │   ├── application.yml
    │   ├── application-dev.yml   # when profiles are used
    │   └── application-prod.yml
    └── test/java/dev/learning/spring/phaseNN/
        └── PhaseNNApplicationTests.java
```

`pom.xml`:

- Parent: `org.springframework.boot:spring-boot-starter-parent:4.2.0` with empty `relativePath`.
- `groupId` `dev.learning.spring`. `artifactId` and `<name>` match the directory. `version` `0.0.1-SNAPSHOT`.
- `<description>` matches the phase README title.
- `<java.version>21</java.version>`.
- `spring-boot-maven-plugin` with no extra configuration.
- Start from `spring-boot-starter`, `spring-boot-starter-web`, `spring-boot-starter-actuator`, and `spring-boot-starter-test` (`test` scope). Add a starter only when the current phase's lesson needs it (`validation`, `aspectj`, and so on). Do not add JPA, Security, or other later-phase starters early.
- Lombok is allowed when the phase already uses it for entities (`provided` scope). Prefer records for DTOs; do not put Lombok on records.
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

Prefer YAML. No `application.properties`.

Base file `src/main/resources/application.yml`:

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

`PhaseNN` matches the phase number (`Phase01`, `Phase02`). Expose only `health` and `info` unless the phase lesson is about Actuator.

When the phase uses Spring profiles (from phase 02):

- Set `spring.profiles.active` in `application.yml` (default `dev` for local learning).
- Put profile-only keys in `application-dev.yml` / `application-prod.yml` (for example `notification.provider`, logging levels). Do not duplicate the server/actuator block into every profile file.

## Java standards

Shared rules (phase 01, refined by later notes):

- Constructor injection. Dependencies are `private final` and assigned in the constructor. No field or setter `@Autowired`.
- Controller depends on the service **interface**, never on `service.impl`.
- Service interface lives in `service` and has no Spring stereotype. Implementation lives in `service.impl`, is named `…Impl`, and carries `@Service`.
- Repository is a concrete `@Repository` class in `repository` until a phase note says to use Spring Data interfaces. In-memory stores may use `ConcurrentHashMap` or `ArrayList`.
- Identifiers are `String`. The service assigns `UUID.randomUUID().toString()` on create unless a lesson seeds fixed ids.
- Timestamps are `LocalDateTime`. Money (when present) is `BigDecimal`.
- Controllers are `@RestController` with a class-level `@RequestMapping`. Return `ResponseEntity`. Reads and writes use `ResponseEntity.ok(...)`. Delete calls the service, then `ResponseEntity.noContent().build()`.
- Imports stay at the top of the file, grouped as `java.*`, then third-party, then `dev.learning.spring`. No inline imports.
- Prefer 4-space indentation for new classes under the phase packages. Leave generated wrapper scripts alone.
- Do not add a Javadoc that only repeats the type name. Short comments that teach a Spring concept (scope, event, advice) are fine.

DTO / domain mapping follows the latest phase note. Phase 01 used API records as the in-memory model; phase 02 separates `entity`, `dto`, and `util` wrappers — use that split going forward.

## Tests

One smoke test per phase: `@SpringBootTest` on `PhaseNNApplicationTests` with `contextLoads()`. Use `spring-boot-starter-test`. Add slice or unit tests when the lesson is about testing, not by default.

## New phase checklist

- [ ] Directory `phase-NN-kebab-name` with wrapper, `.gitattributes`, and own `pom.xml`
- [ ] Own `spring-boot-starter-parent` 4.2.0, Java 21
- [ ] Package `dev.learning.spring.phaseNN` and `PhaseNNApplication`
- [ ] Layers and concern packages match the latest phase notes
- [ ] `application.yml` name, port 8080, actuator `health` and `info` (plus profile files if needed)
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
- Persistence is an in-memory `OrderRepository` (`ArrayList`). No database mapping.
- API types live in `dto` as records. Phase 01 uses the same record shape for the stored model; do not copy that pattern into later phases.
- `OrderNotFoundException` is the not-found type (`@ResponseStatus(HttpStatus.NOT_FOUND)`).
- HTTP base path is `/orders`.

### Phase 2 — Spring Core: IoC, DI and bean lifecycle

Reference module: `phase-02-core-ioc-di`. Package `dev.learning.spring.phase02`.

**Domain terminology**

| Term | Meaning in this phase |
|------|------------------------|
| Maintenance | Aggregate / work request the API manages |
| Technician | Person who can be assigned to a maintenance |
| Entity | Mutable in-memory domain object in `entity`, named `…Entity` |
| Request / Response | Immutable API records in `dto` |
| Wrapper | Static mapper in `util` (`…ResponseWrapper.wrap(...)`) |
| Concern package | Topical package for an IoC lesson (`events`, `aspect`, `scope`, …) |

HTTP base paths: `/maintenance`, `/technicians`.

**Package layout (in addition to the shared layers)**

```
phase02/
├── controller/
├── service/ + service/impl/
├── repository/          # ConcurrentHashMap-backed @Repository
├── entity/              # MaintenanceEntity, TechnicianEntity (Lombok @Data @Builder)
├── dto/                 # …Request, …Response, summary records
├── enums/               # MaintenanceStatus, MaintenanceCategory, MaintenancePriority
├── exception/           # not-found, conflict, generic maintenance errors
├── util/                # MaintenanceResponseWrapper, TechnicianResponseWrapper
├── config/              # @Configuration(proxyBeanMethods = false)
├── notification/        # NotificationService + conditional implementations
├── events/              # record events + @EventListener component
├── aspect/              # @Aspect timing/logging advice
├── lifecycle/           # BeanFactoryPostProcessor, BeanPostProcessor, ready logger
└── scope/               # request / session / prototype demo beans
```

Do not invent numbered lesson packages (`l23_injection`) unless the user asks for that naming. Prefer concern packages that match the Spring topic being taught.

**Entities, DTOs, enums, wrappers**

- Store `…Entity` in `entity`. Use Lombok `@Data`, `@Builder`, `@NoArgsConstructor`, `@AllArgsConstructor` for mutable state.
- API contracts are records in `dto`: create/update **Request** types, **Response** types, and report records. Controllers take `@Valid` request bodies; services accept requests and return responses.
- Domain enums live in `enums` (for example `MaintenanceStatus`: `OPEN`, `ASSIGNED`, `IN_PROGRESS`, `RESOLVED`, `CLOSED`).
- Map entity → response in `util` via a final `…ResponseWrapper` with a private constructor and static `wrap` methods. Controllers and services must not hand-build response records field-by-field when a wrapper exists.

**Validation and exceptions**

- Add `spring-boot-starter-validation` when request records use Jakarta Validation (`@NotBlank`, `@NotNull`, …).
- Controllers annotate mutating bodies with `@Valid`.
- Not-found: `…NotFoundException` + `@ResponseStatus(HttpStatus.NOT_FOUND)`.
- Illegal status / conflict: `@ResponseStatus(HttpStatus.CONFLICT)` (for example `InvalidMaintenanceStatusTransitionException`).
- Unexpected domain failures may use a phase-level `…Exception` with `@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)`.

**Configuration, profiles, and conditional beans**

- `@Configuration(proxyBeanMethods = false)` for configuration classes.
- Profile-specific configuration: `@Profile("dev")` / `@Profile("prod")` (for example seed data only in `DevelopmentConfiguration`).
- Swap implementations with `@ConditionalOnProperty` (for example `notification.provider=console|email` on `NotificationService` implementations). Profile YAML sets the property; do not hard-code the choice in Java beyond the condition.

**Events**

- Domain events are plain records in `events` (do not extend `ApplicationEvent`).
- Publish with `ApplicationEventPublisher` from the service after a successful state change.
- Listen with a `@Component` that uses `@EventListener` methods. Keep side effects (logging, notification) in the listener so the service stays focused on state.

**AOP**

- Add `spring-boot-starter-aspectj` when the phase teaches proxies/advice.
- Aspects are `@Aspect` + `@Component` under `aspect`.
- Pointcuts that must include implementations use `service..*.*` (double-dot) so `service.impl` is covered.

**Scopes and lifecycle**

- Request/session demo beans live in `scope`, annotated with `@RequestScope` / `@SessionScope` and `proxyMode = ScopedProxyMode.TARGET_CLASS` when injected into singletons.
- Prototype beans use `@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)`. Inject `ObjectProvider<T>` into singletons; never cache a prototype in a plain `final` field.
- Bean lifecycle demos (`BeanFactoryPostProcessor`, `BeanPostProcessor`, `ApplicationReadyEvent` listeners) live in `lifecycle`.

**Starters used in this phase**

`spring-boot-starter`, `web`, `actuator`, `validation`, `aspectj`, `test`, plus Lombok (`provided`).

### Phase 3 — Spring Boot fundamentals and internal mechanisms

Reference module: `phase-03-boot-internals`. Package `dev.learning.spring.phase03`.

- Domain stays `Maintenance`, simplified for Boot internals lessons (`facilityName`, `description`, `duration`, `scheduledAt`).
- HTTP base path is `/api/v1/maintenances`. Identifiers are `UUID`. Timestamps are `Instant`.
- Concern packages cover auto-configuration (`config`, `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`), `@ConfigurationProperties`, runners, events, banner, and `logback-spring.xml`.
- `GlobalExceptionHandler` returns `ProblemDetail`. DevTools is optional on the phase POM.

### Phase 4 — Spring MVC and REST API development

Reference module: `phase-04-mvc-rest`. Package `dev.learning.spring.phase04`.

- Start from the Boot skeleton: `Phase04Application`, layer packages, `application.yml`, and `Phase04ApplicationTests`. Add lesson code when the lesson asks for it.
- Keep the shared layers from phase 2: `controller`, `service`, `service.impl`, `repository`, `entity`, `dto`, `enums`, `exception`, `util`, `config`.
- Phase 4 uses Spring Data JPA with PostgreSQL from `infra/docker-compose.yml` (user's choice; overrides the usual "JPA is phase 5" rule for this phase). Datasource settings live in `application.yml` with env-var defaults. Do not add Security starters.
- REST errors belong in `@RestControllerAdvice` as `ProblemDetail`.
- Starters: `spring-boot-starter`, `web`, `actuator`, `validation`, `data-jpa`, `postgresql` (runtime), `test`, plus Lombok (`provided`).
