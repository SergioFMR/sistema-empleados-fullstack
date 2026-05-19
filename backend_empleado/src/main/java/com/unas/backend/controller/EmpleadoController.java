package com.unas.backend.controller;

import com.unas.backend.entidad.Empleado;
import com.unas.backend.repository.EmpleadoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/empleados")
@CrossOrigin(origins = "http://localhost:4200")
public class EmpleadoController {

    @Autowired
    private EmpleadoRepository repository;

    @GetMapping
    public List<Empleado> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Empleado guardar(@RequestBody Empleado empleado) {
        return repository.save(empleado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
    @GetMapping("/buscar")
public List<Empleado> buscar(@RequestParam String texto) {
    return repository.buscar(texto);
}
}