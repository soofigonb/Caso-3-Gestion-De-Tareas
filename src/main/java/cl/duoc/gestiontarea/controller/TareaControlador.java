package cl.duoc.gestiontarea.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.gestiontarea.model.Tarea;
import cl.duoc.gestiontarea.service.TareaServicio;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/v1/tareas")
@RequiredArgsConstructor
public class TareaControlador {

    private final TareaServicio servicio;

    @PostMapping("") // http://localhost:8081/api/v1/tareas
    public ResponseEntity<?> crear(@RequestBody Tarea t){
        try {
            Tarea nueva = servicio.crear(t);
            if (nueva == null) {
                return ResponseEntity.badRequest().body("Datos inválidos");
            }

            return ResponseEntity.status(201).body(nueva);

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error interno");
        }
    }

    @GetMapping("") // http://localhost:8081/api/v1/tareas
    public ResponseEntity <List<Tarea>> obtenerTodos() {
        try {
            List<Tarea> lista = servicio.obtenerTodos();

            if (lista.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.status(200).body(lista);

        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}") //http://localhost:8081/api/v1/tareas/{id}
    public ResponseEntity<String> eliminar(@PathVariable int id){

        try {
            boolean eliminado = servicio.eliminar(id);

            if (eliminado) {
                return ResponseEntity.noContent().build(); // 204
            }

            return ResponseEntity.status(404)
                    .body("Tarea no encontrada");

        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Error interno del servidor");
        }
    }
    
    
}
