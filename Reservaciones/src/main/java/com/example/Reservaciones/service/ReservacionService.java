package com.example.Reservaciones.service;

import com.example.Reservaciones.entity.Reservacion;
import com.example.Reservaciones.repository.ReservacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservacionService {

    @Autowired
    private ReservacionRepository repository;

    // 1. LEER (GET) - Obtener todas las reservaciones
    public List<Reservacion> listarTodas() {
        return repository.findAll();
    }

    // 1.1 LEER (GET) - Obtener una reservación por su ID
    public Optional<Reservacion> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // 2. CREAR (POST) - Guardar una nueva cita
    public Reservacion guardar(Reservacion reservacion) {
        // Por defecto, toda nueva cita entra con estado "PENDIENTE"
        if (reservacion.getEstado() == null || reservacion.getEstado().isEmpty()) {
            reservacion.setEstado("PENDIENTE");
        }
        return repository.save(reservacion);
    }

    // 3. ACTUALIZAR (PUT) - Modificar una cita existente
    public Reservacion actualizar(Long id, Reservacion detallesActualizados) {
        return repository.findById(id).map(reservacion -> {
            reservacion.setCliente(detallesActualizados.getCliente());
            reservacion.setEquipo(detallesActualizados.getEquipo());
            reservacion.setDescripcionFalla(detallesActualizados.getDescripcionFalla());
            reservacion.setFechaCita(detallesActualizados.getFechaCita());
            reservacion.setEstado(detallesActualizados.getEstado());
            return repository.save(reservacion);
        }).orElseThrow(() -> new RuntimeException("Reservación no encontrada con ID: " + id));
    }

    // 4. ELIMINAR (DELETE) - Borrar una cita
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}