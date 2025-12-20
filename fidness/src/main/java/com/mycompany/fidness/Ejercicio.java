
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

import java.io.Serializable;

public class Ejercicio implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String tipo; // pierna, brazo, espalda, cardio...
    private int series;
    private int repeticiones;
    private int duracionMinutos; // opcional

    public Ejercicio(String nombre, String tipo, int series, int repeticiones, int duracionMinutos) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.series = series;
        this.repeticiones = repeticiones;
        this.duracionMinutos = duracionMinutos;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getSeries() { return series; }
    public int getRepeticiones() { return repeticiones; }
    public int getDuracionMinutos() { return duracionMinutos; }

    @Override
    public String toString() {
        return nombre + " - " + series + "x" + repeticiones + " (" + duracionMinutos + " min)";
    }
}

