package com.proyecto.gestion_empleado.Security;

	import com.proyecto.gestion_empleado.Entity.*;
	import com.proyecto.gestion_empleado.Repositorios.*;
	import org.springframework.security.core.authority.SimpleGrantedAuthority;
	import org.springframework.security.core.userdetails.*;
	import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
	
	@Service
	public class CustomUserDetailsService implements UserDetailsService {
		private final UsuarioRepository usuarioRepository;
		
		public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
			this.usuarioRepository = usuarioRepository;	
		}
		
		@Override
		public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		    Usuario usuario = usuarioRepository.findByUsername(username)
		        .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
		    String roles = usuario.getRoles(); //  "ROLE_USER,ROLE_ADMIN"
		    List<SimpleGrantedAuthority> authorities = Arrays.stream(roles.split(","))
		        .map(String::trim)
		        .map(SimpleGrantedAuthority::new)
		        .collect(Collectors.toList());
		    return new User(
		        usuario.getUsername(),
		        usuario.getPassword(),
		        authorities
		    );
		}
	}