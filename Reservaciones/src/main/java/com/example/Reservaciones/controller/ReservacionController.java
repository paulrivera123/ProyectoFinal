package com.example.Reservaciones.controller;

import com.example.Reservaciones.entity.Reservacion;
import com.example.Reservaciones.service.ReservacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservaciones")
@Tag(name = "Reservaciones", description = "Endpoints para la gestión de citas de servicio")
public class ReservacionController {

    @Autowired
    private ReservacionService service;

    @Operation(summary = "Obtener todas las reservaciones", description = "Retorna una lista con todas las citas registradas en la base de datos")
    @GetMapping
    public List<Reservacion> listar() {
        return service.listarTodas();
    }

    @Operation(summary = "Obtener una reservación por ID", description = "Busca y retorna los detalles de una cita en específico")
    @GetMapping("/{id}")
    public ResponseEntity<Reservacion> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear una reservación", description = "Registra una nueva cita en el sistema")
    @PostMapping
    public Reservacion crear(@RequestBody Reservacion reservacion) {
        return service.guardar(reservacion);
    }

    @Operation(summary = "Actualizar una reservación", description = "Modifica los datos o el estado de una cita existente")
    @PutMapping("/{id}")
    public ResponseEntity<Reservacion> actualizar(@PathVariable Long id, @RequestBody Reservacion reservacion) {
        try {
            return ResponseEntity.ok(service.actualizar(id, reservacion));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar una reservación", description = "Borra permanentemente una cita del sistema")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}