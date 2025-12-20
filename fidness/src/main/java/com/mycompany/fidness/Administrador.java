
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

public class Administrador extends Usuario {

    public Administrador(String nombreUsuario, String contrasena, String correo) {
        super(nombreUsuario, contrasena, correo, "admin");
    }

    @Override
    public String mostrarInfo() {
        return "Administrador: " + nombreUsuario;
    }

    public void eliminarUsuario(String nombre, UsuarioDAO dao) throws Exception {
        // ejemplo sencillo de eliminación usando DAO
        if (!dao.eliminarUsuario(nombre)) {
            throw new Exception("No se pudo eliminar usuario: " + nombre);
        }
    }
}
