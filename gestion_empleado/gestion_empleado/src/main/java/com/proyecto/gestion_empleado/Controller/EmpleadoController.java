package com.proyecto.gestion_empleado.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.gestion_empleado.Entity.Empleado;
import com.proyecto.gestion_empleado.Service.EmpleadoService;

@RestController
@RequestMapping("/api/empleados")

public class EmpleadoController {
	
	private final EmpleadoService empleadoService;
	
	public EmpleadoController( EmpleadoService empleadoService) {
		this.empleadoService = empleadoService;	
	}
	
	@GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerEmpleadoPorId(@PathVariable Long id) {
        return empleadoService.obtenerEmpleadoPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
	
	@PostMapping
    public Empleado crearEmpleado(@RequestBody Empleado empleado) {
        return empleadoService.guardarEmpleado(empleado);
	}
    
        @PutMapping("/{id}")
        public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Long id, @RequestBody Empleado empleado) {
            try {
                Empleado empleadoActualizado = empleadoService.actualizarEmpleado(id, empleado);
                return ResponseEntity.ok(empleadoActualizado);
            } catch (RuntimeException e) {
                return ResponseEntity.notFound().build();
            }
        }
        
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> eliminarEmpleado(@PathVariable Long id) {
            try {
                empleadoService.eliminarEmpleado(id);
                return ResponseEntity.noContent().build();
            } catch (Exception e) {
                return ResponseEntity.notFound().build();
            }
        }
    }
        
        
	
