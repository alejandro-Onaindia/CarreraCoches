package com.alejandro.carrera;

public class Coche {

    public static final int META = 100;

    private final String nombre;
    private int posicion;

    public Coche(String nombre) {
        this.nombre = nombre;
        this.posicion = 0;
    }

    public void avanzar(int metros) {
        posicion = Math.min(posicion + metros, META);
    }

    public boolean haLlegado() {
        return posicion == META;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPosicion() {
        return posicion;
    }
}
