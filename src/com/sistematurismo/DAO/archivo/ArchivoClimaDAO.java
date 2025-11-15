// src/com/sistematurismo/dao/archivo/ArchivoClimaDAO.java
package com.sistematurismo.dao.archivo;

import com.sistematurismo.dao.ClimaDAO;
import com.sistematurismo.modelo.Clima;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoClimaDAO implements ClimaDAO {

    private static final String RUTA = "data/climas.data";
    private List<Clima> lista;

    public ArchivoClimaDAO(){ lista = cargar(); }

    @SuppressWarnings("unchecked")
    private List<Clima> cargar(){
        File f = new File(RUTA);
        if (!f.exists()) return new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))){
            return (List<Clima>) ois.readObject();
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

    @Override public void guardar(Clima c) throws Exception {
        lista.add(c);
        guardarEnArchivo();
    }

    @Override public List<Clima> listarPorDestino(int destinoId) throws Exception {
        List<Clima> out = new ArrayList<>();
        for (Clima c : lista) if (c.getDestinoId() == destinoId) out.add(c);
        return out;
    }
}
