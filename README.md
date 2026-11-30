# Carrera de Coches

[![CI](https://github.com/alejandro-Onaindia/CarreraCoches/actions/workflows/ci.yml/badge.svg)](https://github.com/alejandro-Onaindia/CarreraCoches/actions/workflows/ci.yml)

Aplicación web que muestra una carrera de 3 coches (**Verde**, **Azul** y **Rojo**) en una pista de 100 metros.
La lógica de la carrera se calcula en el backend con **Java 21 + Spring Boot** y la web la reproduce animada.

## Cómo funciona

1. Al pulsar **Play**, la web pide la carrera a `GET /api/carrera`.
2. Java juega la carrera completa de una vez, sin pausas: en cada turno, cada coche que aún no ha llegado avanza entre 1 y 5 metros al azar, hasta que llegan los 3.
3. La API devuelve en JSON la posición de cada coche en cada turno y la clasificación final.
4. La web reproduce un turno cada 0,3 s y, al terminar, muestra la clasificación con la posición, el coche y el tiempo (`turno de llegada × 0,3 s`).

Si varios coches llegan en el mismo turno, comparten posición (por ejemplo: 1, 1, 3) y, si empatan en el primer puesto, todos son ganadores.

Las reglas completas están en [`SPEC.md`](SPEC.md).

## Requisitos

- **Java 21** (JDK). No hace falta instalar Maven: el proyecto incluye el wrapper `mvnw`.

## Ejecutar la aplicación

En Windows, desde la raíz del proyecto:

```
.\mvnw.cmd spring-boot:run
```

En Linux o macOS:

```
./mvnw spring-boot:run
```

Después abre http://localhost:8080 en el navegador y pulsa **Play**. Para repetir la carrera, recarga la página.

También puedes ver el JSON de una carrera en http://localhost:8080/api/carrera.

## Ejecutar los tests

```
.\mvnw.cmd test
```

(`./mvnw test` en Linux o macOS). Para lanzar una sola clase de test:

```
.\mvnw.cmd test -Dtest=CarreraTest
```

Los tests no esperan: la carrera se calcula sin pausas y el avance aleatorio se inyecta mediante la interfaz `Dado`,
así que los tests usan un dado con valores controlados (`DadoSecuencia`) para comprobar resultados exactos, con y sin empates.

El CI de GitHub Actions ejecuta todos los tests en cada Pull Request y en cada push a `main`.

## Estructura

```
src/main/java/com/alejandro/carrera/
├── Coche.java                  Nombre y posición; no pasa de la meta (100 m)
├── Dado.java                   Interfaz: metros que avanza un coche en un turno
├── DadoAleatorio.java          Implementación real: entero de 1 a 5
├── Carrera.java                Turnos, clasificación con empates y tiempos
├── Turno.java                  Posiciones de los coches al final de un turno
├── ResultadoCoche.java         Fila de la clasificación
├── CarreraRespuesta.java       JSON que devuelve la API
├── CarreraController.java      GET /api/carrera
└── ConfiguracionCarrera.java   Indica a Spring qué Dado usar

src/main/resources/static/      La web: index.html, styles.css y app.js
src/test/java/...               Tests con JUnit
```
