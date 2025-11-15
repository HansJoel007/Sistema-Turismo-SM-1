// src/com/sistematurismo/dao/archivo/ArchivoRutaDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.RutaDAO;
import com.sistematurismo.modelo.Ruta;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoRutaDAO implements RutaDAO {

    private static final String RUTA = "data/rutas.data";
    private List<Ruta> lista;

    public ArchivoRutaDAO(){ lista = cargar(); }

    @SuppressWarnings("unchecked")
    private List<Ruta> cargar(){
        File f = new File(RUTA);
        if (!f.exists()) return new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            return (List<Ruta>) ois.readObject();
        } catch(Exception e){
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private void guardarEnArchivo() throws Exception {
        File dir = new File("data"); if(!dir.exists()) dir.mkdirs();
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RUTA))){
            oos.writeObject(lista);
        }
    }

    private int siguienteId(){
        int max = 0;
        for (Ruta r : lista) if (r.getId() > max) max = r.getId();
        return max + 1;
    }

    @Override public void guardar(Ruta r) throws Exception {
        if (r.getId() == 0) r.setId(siguienteId());
        lista.add(r);
        guardarEnArchivo();
    }

    @Override public void actualizar(Ruta r) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == r.getId()) {
                lista.set(i, r);
                guardarEnArchivo();
                return;
            }
        }
    }

    @Override public void eliminar(int id) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == id) {
                lista.remove(i);
                break;
            }
        }
        guardarEnArchivo();
    }

    @Override public Ruta buscarPorId(int id) throws Exception {
        for (Ruta r : lista) if (r.getId() == id) return r;
        return null;
    }

    @Override public List<Ruta> listar() throws Exception {
        return new ArrayList<>(lista);
    }
}
