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

    // ✅ Listar todos los empleados
    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }

    // ✅ Obtener empleado por ID
    public Optional<Empleado> obtenerEmpleadoPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    // ✅ Guardar nuevo empleado
    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    // ✅ Actualizar empleado existente
    public Empleado actualizarEmpleado(Long id, Empleado empleadoDetalles) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id " + id));

        // 🧩 Mensajes de depuración (para saber si los datos llegan correctamente)
        System.out.println("📥 Datos recibidos para actualizar empleado ID " + id + ":");
        System.out.println("Nombre: " + empleadoDetalles.getNombre());
        System.out.println("Apellido: " + empleadoDetalles.getApellido());
        System.out.println("Puesto: " + empleadoDetalles.getPuesto());
        System.out.println("Salario: " + empleadoDetalles.getSalario());
        System.out.println("Email: " + empleadoDetalles.getEmail());

        // 🔹 Actualizar los campos
        empleado.setNombre(empleadoDetalles.getNombre());
        empleado.setApellido(empleadoDetalles.getApellido());
        empleado.setPuesto(empleadoDetalles.getPuesto());
        empleado.setSalario(empleadoDetalles.getSalario());
        empleado.setEmail(empleadoDetalles.getEmail());

        // 💾 Guardar cambios en la base de datos
        Empleado actualizado = empleadoRepository.save(empleado);

        System.out.println("✅ Empleado actualizado correctamente: " + actualizado.getId());

        return actualizado;
    }

    // ✅ Eliminar empleado por ID
    public void eliminarEmpleado(Long id) {
        if (!empleadoRepository.existsById(id)) {
            throw new RuntimeException("Empleado no encontrado con id " + id);
        }
        empleadoRepository.deleteById(id);
        System.out.println("🗑️ Empleado eliminado con ID: " + id);
    }
}
