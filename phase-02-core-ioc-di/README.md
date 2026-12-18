# Phase 2 — Spring Core: IoC, DI and bean lifecycle

Critical foundation. Do not rush it.

## Goals

- Understand inversion of control, dependency injection, and how Spring resolves dependencies.
- Work with bean definitions, stereotypes, `@Configuration`, component scanning, and package boundaries.
- Follow bean scopes, initialization, destruction, post-processors, `@Primary`, and `@Qualifier`.
- Handle circular dependencies, lazy initialization, conditions, profiles, events, and AOP proxies.

Lessons in this phase live in concern packages under `dev.learning.spring.phase02` (such as `config`, `notification`, `events`, `aspect`, `lifecycle`, and `scope`) inside this one application. They are not separate apps.

## Lessons

- **Core DI & layered API** (`controller`, `service`, `service.impl`, `repository`, `entity`, `dto`, `enums`, `exception`, `util`): Maintenance and technician API using constructor injection, `@Valid` records, and static response wrappers.
- **Configuration & profiles** (`config`, `application-dev.yml`, `application-prod.yml`): `@Configuration(proxyBeanMethods = false)`, `@Bean` definitions, and `@Profile("dev")` / `@Profile("prod")` startup behavior.
- **Conditional beans** (`notification`): `NotificationService` implementations swapped via `@ConditionalOnProperty` (`notification.provider`).
- **Application events** (`events`): Plain record events published with `ApplicationEventPublisher` and handled by `@EventListener`.
- **AOP & proxies** (`aspect`): `@Aspect` `@Around` timing and request-correlated logging across `service..*.*`.
- **Bean lifecycle** (`lifecycle`): `BeanFactoryPostProcessor`, `BeanPostProcessor`, and `ApplicationReadyEvent` startup logging.
- **Bean scopes** (`scope`): `@RequestScope`, `@SessionScope` (scoped proxies), and `@Scope(SCOPE_PROTOTYPE)` resolved via `ObjectProvider`.
