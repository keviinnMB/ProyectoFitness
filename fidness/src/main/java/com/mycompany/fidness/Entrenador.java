
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

public class Entrenador extends Usuario {
    private String especialidad;

    public Entrenador(String nombreUsuario, String contrasena, String correo, String especialidad) {
        super(nombreUsuario, contrasena, correo, "entrenador");
        this.especialidad = especialidad;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public String mostrarInfo() {
        return "Entrenador: " + nombreUsuario + " - Especialidad: " + especialidad;
    }

    // Método específico
    public void asignarRutina(Rutina r, Usuario u) {
        // ejemplo simple: asignar rutina (en un sistema real habría persistencia)
        System.out.println("Asignando rutina '" + r.getNombre() + "' a " + u.getNombreUsuario());
    }
}
