// src/com/sistematurismo/dao/archivo/ArchivoEventoDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.EventoDAO;
import com.sistematurismo.modelo.Evento;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoEventoDAO implements EventoDAO {

    private static final String RUTA = "data/eventos.data";
    private List<Evento> lista;

    public ArchivoEventoDAO(){ lista = cargar(); }

    @SuppressWarnings("unchecked")
    private List<Evento> cargar(){
        File f = new File(RUTA);
        if (!f.exists()) return new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            return (List<Evento>) ois.readObject();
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
        for (Evento e : lista) if (e.getId() > max) max = e.getId();
        return max + 1;
    }

    @Override public void guardar(Evento e) throws Exception {
        if (e.getId() == 0) e.setId(siguienteId());
        lista.add(e);
        guardarEnArchivo();
    }

    @Override public void actualizar(Evento e) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == e.getId()) {
                lista.set(i, e);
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

    @Override public Evento buscarPorId(int id) throws Exception {
        for (Evento e : lista) if (e.getId() == id) return e;
        return null;
    }

    @Override public List<Evento> listar() throws Exception {
        return new ArrayList<>(lista);
    }
}
