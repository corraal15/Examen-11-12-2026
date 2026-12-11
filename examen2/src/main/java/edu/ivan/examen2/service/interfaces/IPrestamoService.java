package edu.ivan.examen2.service.interfaces;

import org.springframework.stereotype.Service;

import edu.ivan.examen2.dtos.PrestamoRequestDTO;
import edu.ivan.examen2.dtos.PrestamoResponseDTO;

@Service
public interface IPrestamoService {
   
    

    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO pRDto);
    
}

