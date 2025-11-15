// src/com/sistematurismo/dao/archivo/ArchivoUsuarioDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.UsuarioDAO;
import com.sistematurismo.modelo.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoUsuarioDAO implements UsuarioDAO {

    private static final String RUTA = "data/usuarios.data";
    private List<Usuario> lista;

    public ArchivoUsuarioDAO() {
        lista = cargar();
    }

    @SuppressWarnings("unchecked")
    private List<Usuario> cargar() {
        File f = new File(RUTA);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<Usuario>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private void guardarEnArchivo() throws Exception {
        File dir = new File("data");
        if (!dir.exists()) dir.mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RUTA))) {
            oos.writeObject(lista);
        }
    }

    private int siguienteId() {
        int max = 0;
        for (Usuario u : lista) if (u.getId() > max) max = u.getId();
        return max + 1;
    }

    @Override
    public void guardar(Usuario u) throws Exception {
        if (u.getId() == 0) u.setId(siguienteId());
        lista.add(u);
        guardarEnArchivo();
    }

    @Override
    public void actualizar(Usuario u) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == u.getId()) {
                lista.set(i, u);
                guardarEnArchivo();
                return;
            }
        }
    }

    @Override
    public void eliminar(int id) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == id) {
                lista.remove(i);
                break;
            }
        }
        guardarEnArchivo();
    }

    @Override
    public Usuario buscarPorId(int id) throws Exception {
        for (Usuario u : lista) if (u.getId() == id) return u;
        return null;
    }

    @Override
    public Usuario buscarPorUsername(String username) throws Exception {
        for (Usuario u : lista) {
            if (u.getUsername() != null &&
                    u.getUsername().equalsIgnoreCase(username)) {
                return u;
            }
        }
        return null;
    }

    @Override
    public List<Usuario> listarTodos() throws Exception {
        return new ArrayList<>(lista);
    }
}
