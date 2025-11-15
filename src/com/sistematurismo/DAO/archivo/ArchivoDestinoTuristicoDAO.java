// src/com/sistematurismo/dao/archivo/ArchivoDestinoTuristicoDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.DestinoTuristicoDAO;
import com.sistematurismo.modelo.DestinoTuristico;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoDestinoTuristicoDAO implements DestinoTuristicoDAO {

    private static final String RUTA = "data/destinos.data";
    private List<DestinoTuristico> lista;

    public ArchivoDestinoTuristicoDAO(){ lista = cargar(); }

    @SuppressWarnings("unchecked")
    private List<DestinoTuristico> cargar(){
        File f = new File(RUTA);
        if (!f.exists()) return new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            return (List<DestinoTuristico>) ois.readObject();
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
        for (DestinoTuristico d : lista) if (d.getId() > max) max = d.getId();
        return max + 1;
    }

    @Override public void guardar(DestinoTuristico d) throws Exception {
        if (d.getId() == 0) d.setId(siguienteId());
        lista.add(d);
        guardarEnArchivo();
    }

    @Override public void actualizar(DestinoTuristico d) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == d.getId()) {
                lista.set(i, d);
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

    @Override public DestinoTuristico buscarPorId(int id) throws Exception {
        for (DestinoTuristico d : lista) if (d.getId() == id) return d;
        return null;
    }

    @Override public List<DestinoTuristico> listar() throws Exception {
        return new ArrayList<>(lista);
    }
}
