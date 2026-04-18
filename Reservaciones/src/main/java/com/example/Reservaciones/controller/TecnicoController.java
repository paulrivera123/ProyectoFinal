package com.example.Reservaciones.controller;

import com.example.Reservaciones.entity.Tecnico;
import com.example.Reservaciones.repository.TecnicoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tecnicos")
@Tag(name = "Técnicos", description = "Gestión del personal de soporte")
public class TecnicoController {

    @Autowired
    private TecnicoRepository repository;

    @Operation(summary = "Obtener técnicos", description = "Lista todo el personal de soporte")
    @GetMapping
    public List<Tecnico> listar() {
        return repository.findAll();
    }

    @Operation(summary = "Registrar técnico", description = "Agrega un nuevo técnico al sistema")
    @PostMapping
    public Tecnico crear(@RequestBody Tecnico tecnico) {
        return repository.save(tecnico);
    }


    @Operation(summary = "Actualizar técnico", description = "Modifica los datos de un técnico existente mediante su ID")
    @PutMapping("/{id}")
    public ResponseEntity<Tecnico> actualizar(@PathVariable Long id, @RequestBody Tecnico detallesActualizados) {
        return repository.findById(id).map(tecnico -> {
            tecnico.setNombre(detallesActualizados.getNombre());
            tecnico.setEspecialidad(detallesActualizados.getEspecialidad());
            tecnico.setTurno(detallesActualizados.getTurno());
            return ResponseEntity.ok(repository.save(tecnico));
        }).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar técnico", description = "Borra un técnico del sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}