// src/com/sistematurismo/dao/archivo/ArchivoRecomendacionDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.RecomendacionDAO;
import com.sistematurismo.modelo.Recomendacion;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoRecomendacionDAO implements RecomendacionDAO {

    private static final String RUTA = "data/recomendaciones.data";
    private List<Recomendacion> lista;

    public ArchivoRecomendacionDAO(){ lista = cargar(); }

    @SuppressWarnings("unchecked")
    private List<Recomendacion> cargar(){
        File f = new File(RUTA);
        if (!f.exists()) return new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            return (List<Recomendacion>) ois.readObject();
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
        for (Recomendacion r : lista) if (r.getId() > max) max = r.getId();
        return max + 1;
    }

    @Override public void guardar(Recomendacion r) throws Exception {
        if (r.getId() == 0) r.setId(siguienteId());
        lista.add(r);
        guardarEnArchivo();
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

    @Override public List<Recomendacion> listarPorTurista(int turistaId) throws Exception {
        List<Recomendacion> out = new ArrayList<>();
        for (Recomendacion r : lista) if (r.getTuristaId() == turistaId) out.add(r);
        return out;
    }
}
