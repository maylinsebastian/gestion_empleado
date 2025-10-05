package com.proyecto.gestion_empleado.Entity;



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
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;
	  private String username;
      private String password;
      private String roles;
	    

      // Getters y setters
      public String getUsername() {
          return username;
      }
  
      public void setUsername(String username) {
          this.username = username;
      }
  
      public String getPassword() {
          return password;
      }
  
      public void setPassword(String password) {
          this.password = password;
      }
  
      public String getRoles() {
          return roles;
      }
  
      public void setRoles(String roles) {
          this.roles = roles;
      }
  }
	
	


