package cl.duoc.gestiontarea.repository;

import java.util.List;
import java.util.ArrayList;

import cl.duoc.gestiontarea.model.Tarea;

import org.springframework.stereotype.Repository;

@Repository
public class TareaRepositorio {

    private List<Tarea> listaDeTareas = new ArrayList<>();

    public Tarea crearTarea(Tarea t){
        listaDeTareas.add(t);
        return t;
    }

    public List<Tarea> findByAll(){
        return listaDeTareas;
    }

    public boolean delete(int id){
        Tarea tarea = listaDeTareas.stream()
            .filter(t -> t.getId() == id)
            .findFirst()
            .orElse(null);

        if (tarea != null) {
            listaDeTareas.remove(tarea); 
            return true;
        }
        return false;
    }



}
