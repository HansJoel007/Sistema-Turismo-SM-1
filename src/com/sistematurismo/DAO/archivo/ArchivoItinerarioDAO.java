// src/com/sistematurismo/dao/archivo/ArchivoItinerarioDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.ItinerarioDAO;
import com.sistematurismo.modelo.Itinerario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoItinerarioDAO implements ItinerarioDAO {

    private static final String RUTA = "data/itinerarios.data";
    private List<Itinerario> lista;

    public ArchivoItinerarioDAO(){ lista = cargar(); }

    @SuppressWarnings("unchecked")
    private List<Itinerario> cargar(){
        File f = new File(RUTA);
        if (!f.exists()) return new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            return (List<Itinerario>) ois.readObject();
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
        for (Itinerario it : lista) if (it.getId() > max) max = it.getId();
        return max + 1;
    }

    @Override public void guardar(Itinerario i) throws Exception {
        if (i.getId() == 0) i.setId(siguienteId());
        lista.add(i);
        guardarEnArchivo();
    }

    @Override public void actualizar(Itinerario i) throws Exception {
        for (int x = 0; x < lista.size(); x++) {
            if (lista.get(x).getId() == i.getId()) {
                lista.set(x, i);
                guardarEnArchivo();
                return;
            }
        }
    }

    @Override public void eliminar(int id) throws Exception {
        for (int x = 0; x < lista.size(); x++) {
            if (lista.get(x).getId() == id) {
                lista.remove(x);
                break;
            }
        }
        guardarEnArchivo();
    }

    @Override public Itinerario buscarPorId(int id) throws Exception {
        for (Itinerario it : lista) if (it.getId() == id) return it;
        return null;
    }

    @Override public List<Itinerario> listar() throws Exception {
        return new ArrayList<>(lista);
    }
}
