// Duración de cada turno en la web. La lógica de la carrera (Java) no tiene pausas:
// devuelve todos los turnos de golpe y aquí se reproducen uno a uno.
const DURACION_TURNO_MS = 300;

const COLORES = {
    Verde: 'var(--verde)',
    Azul: 'var(--azul)',
    Rojo: 'var(--rojo)',
};

const botonPlay = document.getElementById('play');
const estado = document.getElementById('estado');
const seccionClasificacion = document.getElementById('clasificacion');
const cuerpoClasificacion = seccionClasificacion.querySelector('tbody');

botonPlay.addEventListener('click', empezarCarrera);

async function empezarCarrera() {
    // Para repetir la carrera se recarga la página (SPEC, sección 4).
    botonPlay.disabled = true;
    estado.textContent = 'Preparando la carrera…';

    let carrera;
    try {
        const respuesta = await fetch('/api/carrera');
        if (!respuesta.ok) {
            throw new Error(`HTTP ${respuesta.status}`);
        }
        carrera = await respuesta.json();
    } catch (error) {
        estado.textContent = 'No se ha podido cargar la carrera. Recarga la página para intentarlo de nuevo.';
        return;
    }

    estado.textContent = '¡En marcha!';
    await reproducirTurnos(carrera.turnos);
    mostrarClasificacion(carrera.clasificacion);
    estado.textContent = 'Carrera terminada. Recarga la página para repetirla.';
}

async function reproducirTurnos(turnos) {
    for (const turno of turnos) {
        moverCoches(turno.posiciones);
        await esperar(DURACION_TURNO_MS);
    }
}

function moverCoches(posiciones) {
    for (const [nombre, metros] of Object.entries(posiciones)) {
        const coche = document.querySelector(`.coche[data-nombre="${nombre}"]`);
        if (coche) {
            coche.style.setProperty('--pos', metros);
        }
    }
}

function mostrarClasificacion(clasificacion) {
    cuerpoClasificacion.replaceChildren();

    for (const resultado of clasificacion) {
        const fila = document.createElement('tr');
        if (resultado.posicion === 1) {
            fila.classList.add('ganador');
        }

        const celdaPosicion = document.createElement('td');
        celdaPosicion.textContent = `${resultado.posicion}º`;

        const celdaCoche = document.createElement('td');
        const punto = document.createElement('span');
        punto.className = 'punto';
        punto.style.background = COLORES[resultado.nombre] ?? 'currentColor';
        celdaCoche.append(punto, resultado.nombre);

        const celdaTiempo = document.createElement('td');
        celdaTiempo.className = 'tiempo';
        celdaTiempo.textContent = formatearTiempo(resultado.tiempo);

        fila.append(celdaPosicion, celdaCoche, celdaTiempo);
        cuerpoClasificacion.append(fila);
    }

    seccionClasificacion.hidden = false;
}

// 10.5 -> "10,5 s"
function formatearTiempo(segundos) {
    return `${segundos.toFixed(1).replace('.', ',')} s`;
}

function esperar(ms) {
    return new Promise(resolver => setTimeout(resolver, ms));
}
