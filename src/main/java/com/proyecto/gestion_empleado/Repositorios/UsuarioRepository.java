package com.proyecto.gestion_empleado.Repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.gestion_empleado.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
	Optional<Usuario> findByUsername (String username);
	boolean existsByUsername(String username);
}
