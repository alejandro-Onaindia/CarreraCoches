# SPEC — Carrera de Coches

> Estado: **v1.0** · 29/11/2026

## 1. Objetivo

Aplicación web que muestra una carrera lineal de 3 coches, desde una línea de salida hasta una meta. La lógica de la carrera se calcula en el backend (Java + Spring Boot) y la web la muestra animada.

## 2. Reglas de la carrera

- **Coches**: 3, con nombres fijos: **Verde**, **Azul** y **Rojo**.
- **Distancia**: la pista mide **100 metros**. Todos los coches salen desde 0 m.
- **Avance**: la carrera se juega por turnos. En cada turno, cada coche avanza una cantidad aleatoria de **entre 1 y 5 metros** (ambos incluidos). Así todos los coches avanzan en cada turno.
- **Llegada**: un coche termina al alcanzar o superar los 100 m. Su posición se queda en 100 m (no se pasa de la meta).
- **Final**: la carrera sigue hasta que **los 3 coches** han llegado a la meta, para poder mostrar la clasificación completa.
- **Empates**: si dos o más coches llegan en el mismo turno, comparten la misma posición en la clasificación. Si empatan en el primer puesto, **todos ellos son ganadores**. El siguiente puesto salta tantas posiciones como coches empatados (por ejemplo: 1, 1, 3).
- **Tiempo**: cada turno dura **0,3 segundos**. El tiempo de un coche es `turno en que llega × 0,3 s`. Por ejemplo, si llega en el turno 35, su tiempo es 10,5 s. Se muestra con un decimal.

## 3. Qué ve el usuario en la web

1. Al abrir la página: la pista con los 3 coches en la línea de salida y un botón **Play**.
2. Al pulsar Play: los coches avanzan un turno cada 0,3 s hasta la meta, deslizándose entre posiciones. Duración aproximada de la carrera: entre 10 y 12 segundos.
3. Al terminar: debajo de la pista aparece la **clasificación** (posición, coche y tiempo).

## 4. Fuera de alcance

Todo lo que no aparece en este documento. Por ejemplo, para que quede claro:

- Más de 3 coches, o nombres elegidos por el usuario.
- Botón para repetir la carrera (para repetirla se recarga la página).
- Guardar resultados o historial de carreras.
- Usuarios, apuestas, sonido y diseño responsive para móvil.

## 5. Definición de terminado

El proyecto está terminado cuando:

- [x] Se cumplen todas las reglas de la sección 2.
- [x] La web hace todo lo descrito en la sección 3.
- [x] La lógica de la carrera tiene tests con JUnit y todos pasan.
- [x] El CI de GitHub Actions está en verde en `main`.
- [x] El README explica cómo ejecutar el proyecto y los tests.
- [x] Se ha probado a mano en el navegador y no hay errores en la consola.

## 6. Decisiones técnicas

- **Java calcula la carrera completa de una vez**, sin pausas, y la devuelve a la web como una lista de turnos en JSON. La lógica no contiene esperas, para que los tests sean instantáneos.
- **La web reproduce los turnos** uno a uno cada 0,3 s. La pausa es solo de presentación.
- **El avance aleatorio se inyecta** en la carrera (interfaz `Dado`), para que los tests puedan usar valores controlados.
