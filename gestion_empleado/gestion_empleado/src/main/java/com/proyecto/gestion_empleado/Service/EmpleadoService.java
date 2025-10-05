package com.proyecto.gestion_empleado.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.proyecto.gestion_empleado.Entity.Empleado;
import com.proyecto.gestion_empleado.Repositorios.EmpleadoRepository;


@Service
public class EmpleadoService {
	private final EmpleadoRepository empleadoRepository;
    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }
    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }
    public Optional<Empleado> obtenerEmpleadoPorId(Long id) {
        return empleadoRepository.findById(id);
    }
    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }
    public Empleado actualizarEmpleado(Long id, Empleado empleadoDetalles) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id " + id));
        empleado.setNombre(empleadoDetalles.getNombre());
        empleado.setApellido(empleadoDetalles.getApellido());
        empleado.setEmail(empleadoDetalles.getEmail());
        empleado.setPuesto(empleadoDetalles.getPuesto());
        return empleadoRepository.save(empleado);
    }
    public void eliminarEmpleado(Long id) {
        empleadoRepository.deleteById(id);
    }
}
	 


