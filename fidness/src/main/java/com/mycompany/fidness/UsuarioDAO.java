
/**
 *
 * @author kevin
 */

package com.mycompany.fidness;

import java.io.*;
import java.util.ArrayList;

public class UsuarioDAO {
    private static final String FILE_NAME = "usuarios_fidness.dat";

    public static ArrayList<Usuario> leerUsuarios() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            Object obj = in.readObject();
            if (obj instanceof ArrayList) {
                return (ArrayList<Usuario>) obj;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public static boolean guardarUsuarios(ArrayList<Usuario> lista) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(lista);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean agregarUsuario(Usuario u) {
        ArrayList<Usuario> lista = leerUsuarios();
        for (Usuario ex : lista) {
            if (ex.getNombreUsuario().equalsIgnoreCase(u.getNombreUsuario())) return false;
        }
        lista.add(u);
        return guardarUsuarios(lista);
    }

    public static boolean eliminarUsuario(String nombre) {
        ArrayList<Usuario> lista = leerUsuarios();
        boolean removed = lista.removeIf(u -> u.getNombreUsuario().equalsIgnoreCase(nombre));
        if (removed) return guardarUsuarios(lista);
        return false;
    }

    public static Usuario buscarUsuario(String nombre, String contrasena) {
        ArrayList<Usuario> lista = leerUsuarios();
        for (Usuario u : lista) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombre) && u.getContrasena().equals(contrasena)) {
                return u;
            }
        }
        return null;
    }
}

