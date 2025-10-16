package com.proyecto.gestion_empleado.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "empleados")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String nombre;
	    private String apellido;
	    private String puesto;
	    private Double salario;
	    private String email;

	    // ✅ Constructores
	    public Empleado() {}

	    public Empleado(String nombre, String apellido, String puesto, Double salario, String email) {
	        this.nombre = nombre;
	        this.apellido = apellido;
	        this.puesto = puesto;
	        this.salario = salario;
	        this.email = email;
	    }

	    // ✅ Getters y Setters
	    public Long getId() {
	        return id;
	    }
	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getNombre() {
	        return nombre;
	    }
	    public void setNombre(String nombre) {
	        this.nombre = nombre;
	    }

	    public String getApellido() {
	        return apellido;
	    }
	    public void setApellido(String apellido) {
	        this.apellido = apellido;
	    }

	    public String getPuesto() {
	        return puesto;
	    }
	    public void setPuesto(String puesto) {
	        this.puesto = puesto;
	    }

	    public Double getSalario() {
	        return salario;
	    }
	    public void setSalario(Double salario) {
	        this.salario = salario;
	    }

	    public String getEmail() {
	        return email;
	    }
	    public void setEmail(String email) {
	        this.email = email;
	    }
	}