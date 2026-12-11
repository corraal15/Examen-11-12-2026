package edu.ivan.examen2.repositories;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ivan.examen2.entities.Prestamo;
import edu.ivan.examen2.entities.Usuario;

public interface IPrestamoRepository extends JpaRepository<Prestamo, Long>{
        
     List<Prestamo> findAllByUsuario(Usuario usuario);


}
