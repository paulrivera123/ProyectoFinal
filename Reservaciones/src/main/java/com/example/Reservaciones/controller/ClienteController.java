package com.example.Reservaciones.controller;

import com.example.Reservaciones.entity.Cliente;
import com.example.Reservaciones.repository.ClienteRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Gestión del directorio de clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    @Operation(summary = "Obtener clientes", description = "Lista todos los clientes registrados")
    @GetMapping
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Operation(summary = "Registrar cliente", description = "Agrega un nuevo cliente a la base de datos")
    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    @Operation(summary = "Actualizar cliente", description = "Modifica los datos de un cliente existente mediante su ID")
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente detallesActualizados) {
        return repository.findById(id).map(cliente -> {
            cliente.setNombre(detallesActualizados.getNombre());
            cliente.setCorreo(detallesActualizados.getCorreo());
            cliente.setTelefono(detallesActualizados.getTelefono());
            cliente.setEmpresa(detallesActualizados.getEmpresa());
            return ResponseEntity.ok(repository.save(cliente));
        }).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar cliente", description = "Borra un cliente del directorio")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}