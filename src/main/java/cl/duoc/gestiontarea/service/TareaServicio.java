package cl.duoc.gestiontarea.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.duoc.gestiontarea.model.Tarea;
import cl.duoc.gestiontarea.repository.TareaRepositorio;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TareaServicio {

    private final TareaRepositorio repo;

    public Tarea crear (Tarea t){
        if (t == null ||
            t.getTitulo() == null || t.getTitulo().isEmpty() ||
            t.getDescripcion() == null || t.getDescripcion().isEmpty()) {
            return null;
        }

        t.setCompletada(false);
        return repo.crearTarea(t);
    }

    public List<Tarea> obtenerTodos(){
        return repo.findByAll();
    }

    public boolean eliminar(int id){
        if (id <= 0) {
            return false;
        }

        return repo.delete(id);
    }

}
