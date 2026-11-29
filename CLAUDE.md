# CLAUDE.md — Carrera de Coches

## Contexto
- Proyecto de aprendizaje y portfolio. El desarrollador está aprendiendo: explica en español, guía con pistas y no escribas tú la lógica de negocio (`Coche`, `Dado`, `Carrera`, controlador, `app.js`) salvo que te lo pida expresamente.
- La fuente de verdad de los requisitos es `SPEC.md`. Si algo no está ahí, pregunta antes de inventarlo.

## Comandos (Windows, desde la raíz del proyecto)
- Tests: `.\mvnw.cmd test`
- Un solo test: `.\mvnw.cmd test -Dtest=NombreDelTest`
- Arrancar: `.\mvnw.cmd spring-boot:run` → http://localhost:8080
- (El wrapper `mvnw` existe a partir de la Issue #1.)

## Flujo de trabajo
- Nunca trabajar ni hacer commit directamente en `main`.
- Una rama por Issue: `feature/<número>-<descripcion-corta>` (ej. `feature/3-clase-coche`).
- Commits pequeños con Conventional Commits y espacio tras los dos puntos: `feat: ...`, `fix: ...`, `test: ...`, `docs: ...`, `build: ...`, `ci: ...`.
- Añadir archivos concretos con `git add <archivo>`; revisar `git status` antes de cada commit.
- Pull Request por rama, con `Closes #<número>` en la descripción. El merge lo hace el desarrollador.
- Para GitHub (Issues, PR) usar `gh`. Antes de crear o modificar nada en GitHub, enseña el contenido y espera confirmación.

## Convenciones de código
- Java 21, paquete `com.alejandro.carrera`.
- Nombres de clases, métodos y variables en español.
- La lógica de la carrera no contiene pausas ni `Thread.sleep`: la animación de 0,3 s es solo de la web.
- El avance aleatorio se inyecta mediante la interfaz `Dado` para poder testear con valores controlados.
