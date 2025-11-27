package service;

import model.Persona;
import repository.GenericRepository;

import java.util.List;

public class PersonaService {

    private GenericRepository<Persona> repo;

    public PersonaService(String ruta) {
        this.repo = new GenericRepository<>(ruta);
    }

    /**
     * Crea una persona solo si:
     *  - No existe otro con el mismo ID
     *  - No existe otro con el mismo nombre (ignorando mayúsculas/minúsculas)
     * @return true si se creó, false si hubo duplicado
     */
    public boolean crear(Persona p) {
        for (Persona existente : repo.leer()) {
            if (existente.getId() == p.getId()) {
                System.out.println("❌ Ya existe una persona con el ID: " + p.getId());
                return false;
            }
            if (existente.getNombre().equalsIgnoreCase(p.getNombre())) {
                System.out.println("❌ Ya existe una persona con el nombre: " + p.getNombre());
                return false;
            }
        }
        repo.crear(p);
        return true;
    }

    public List<Persona> listar() {
        return repo.leer();
    }

    public Persona buscar(int id) {
        return repo.buscarPorId(id);
    }

    public void actualizar(Persona p) {
        repo.actualizar(p.getId(), p);
    }

    public void eliminar(int id) {
        repo.eliminar(id);
    }
}
