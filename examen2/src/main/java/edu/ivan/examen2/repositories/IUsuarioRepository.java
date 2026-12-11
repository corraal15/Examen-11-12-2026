package edu.ivan.examen2.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ivan.examen2.entities.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario,Long>{
    
}
