// src/com/sistematurismo/dao/archivo/ArchivoTransporteDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.TransporteDAO;
import com.sistematurismo.modelo.Transporte;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoTransporteDAO implements TransporteDAO {

    private static final String RUTA = "data/transportes.data";
    private List<Transporte> lista;

    public ArchivoTransporteDAO(){ lista = cargar(); }

    @SuppressWarnings("unchecked")
    private List<Transporte> cargar(){
        File f = new File(RUTA);
        if (!f.exists()) return new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            return (List<Transporte>) ois.readObject();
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
        for (Transporte t : lista) if (t.getId() > max) max = t.getId();
        return max + 1;
    }

    @Override public void guardar(Transporte t) throws Exception {
        if (t.getId() == 0) t.setId(siguienteId());
        lista.add(t);
        guardarEnArchivo();
    }

    @Override public void actualizar(Transporte t) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == t.getId()) {
                lista.set(i, t);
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

    @Override public Transporte buscarPorId(int id) throws Exception {
        for (Transporte t : lista) if (t.getId() == id) return t;
        return null;
    }

    @Override public List<Transporte> listar() throws Exception {
        return new ArrayList<>(lista);
    }
}
