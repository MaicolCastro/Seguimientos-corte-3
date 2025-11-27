package repository;

import model.Identificable;
import util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class GenericRepository<T extends Identificable> {

    private String ruta;
    private List<T> lista;

    public GenericRepository(String ruta) {
        this.ruta = ruta;
        this.lista = FileUtil.cargar(ruta);
        if (this.lista == null) this.lista = new ArrayList<>();
    }

    public void crear(T obj) {
        lista.add(obj);
        FileUtil.guardar(ruta, lista);
    }

    public List<T> leer() {
        return lista;
    }

    public T buscarPorId(int id) {
        for (T obj : lista) {
            if (obj.getId() == id) {
                return obj;
            }
        }
        return null;
    }

    public void actualizar(int id, T nuevoObjeto) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == id) {
                lista.set(i, nuevoObjeto);
                FileUtil.guardar(ruta, lista);
                return;
            }
        }
    }

    public void eliminar(int id) {
        lista.removeIf(obj -> obj.getId() == id);
        FileUtil.guardar(ruta, lista);
    }
}
