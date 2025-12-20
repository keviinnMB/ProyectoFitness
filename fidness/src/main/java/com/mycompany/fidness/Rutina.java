
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

import java.io.Serializable;
import java.util.ArrayList;

public class Rutina implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String nombre;
    private String nivel; // principiante/intermedio/avanzado
    private ArrayList<Ejercicio> ejercicios = new ArrayList<>();

    public Rutina(String id, String nombre, String nivel) {
        this.id = id;
        this.nombre = nombre;
        this.nivel = nivel;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getNivel() { return nivel; }

    public void agregarEjercicio(Ejercicio e) { ejercicios.add(e); }
    public void eliminarEjercicio(Ejercicio e) { ejercicios.remove(e); }
    public ArrayList<Ejercicio> getEjercicios() { return ejercicios; }

    @Override
    public String toString() {
        return nombre + " (" + nivel + ") - " + ejercicios.size() + " ejercicios";
    }
}

