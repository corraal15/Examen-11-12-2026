package edu.ivan.examen2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ivan.examen2.entities.Libro;

public interface ILibroRepository extends JpaRepository<Libro,Long>{

}
