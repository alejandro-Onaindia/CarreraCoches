# SPEC — Carrera de Coches

> Estado: **borrador v0.1** · Las decisiones marcadas con ⚠️ están pendientes (ver la sección 6).

## 1. Objetivo

Aplicación web que muestra una carrera lineal de 3 coches, desde una línea de salida hasta una meta. La lógica de la carrera se calcula en el backend (Java + Spring Boot) y la web la muestra animada.

## 2. Reglas de la carrera

- **Coches**: 3, con nombres fijos: **Verde**, **Azul** y **Rojo**.
- **Distancia**: la pista mide **100 metros**. Todos los coches salen desde 0 m.
- **Avance**: la carrera se juega por turnos. En cada turno, cada coche avanza una cantidad aleatoria de metros. ⚠️ *Por decidir: el rango exacto (ver 6.1).*
- **Llegada**: un coche termina al alcanzar o superar los 100 m. Su posición se queda en 100 m (no se pasa de la meta).
- **Final**: la carrera sigue hasta que **los 3 coches** han llegado a la meta, para poder mostrar la clasificación completa.
- **Empates**: si dos o más coches llegan en el mismo turno, comparten la misma posición en la clasificación. Si empatan en el primer puesto, **todos ellos son ganadores**.
- **Tiempo**: el tiempo de cada coche se calcula a partir del turno en que llega a la meta. ⚠️ *Por decidir: cuánto vale un turno (ver 6.2).*

## 3. Qué ve el usuario en la web

1. Al abrir la página: la pista con los 3 coches en la línea de salida y un botón **Play**.
2. Al pulsar Play: los coches avanzan turno a turno hasta la meta.
3. Al terminar: debajo de la pista aparece la **clasificación** (posición, coche y tiempo).

## 4. Fuera de alcance

Todo lo que no aparece en este documento. Por ejemplo, para que quede claro:

- Más de 3 coches, o nombres elegidos por el usuario.
- Botón para repetir la carrera (para repetirla se recarga la página).
- Guardar resultados o historial de carreras.
- Usuarios, apuestas, sonido y diseño responsive para móvil.

## 5. Definición de terminado

El proyecto está terminado cuando:

- [ ] Se cumplen todas las reglas de la sección 2.
- [ ] La web hace todo lo descrito en la sección 3.
- [ ] La lógica de la carrera tiene tests con JUnit y todos pasan.
- [ ] El CI de GitHub Actions está en verde en `main`.
- [ ] El README explica cómo ejecutar el proyecto y los tests.
- [ ] Se ha probado a mano en el navegador y no hay errores en la consola.

## 6. Decisiones pendientes

### 6.1 Rango de avance por turno
"Intervalos aleatorios de 5 metros" se puede entender de varias formas:
- **A)** Entre 1 y 5 metros por turno (1, 2, 3, 4 o 5).
- **B)** Entre 0 y 5 metros por turno (un coche puede quedarse parado).
- **C)** Saltos fijos de 5 en 5: 0, 5, 10 o 15 metros.

### 6.2 Qué significa "tiempo"
- **A)** Cada turno equivale a 1 segundo simulado (si un coche llega en el turno 25, su tiempo es 25 s).
- **B)** Otro valor por turno (por ejemplo, 0,5 s).
