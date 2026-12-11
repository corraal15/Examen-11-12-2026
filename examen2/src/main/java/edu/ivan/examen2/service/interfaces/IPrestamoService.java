package edu.ivan.examen2.service.interfaces;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.ivan.examen2.dtos.PrestamoRequestDTO;
import edu.ivan.examen2.dtos.PrestamoResponseDTO;

@Service
public interface IPrestamoService {
   
    

    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO pRDto);
    public List<PrestamoResponseDTO> listarPrestamosPorUsuario(Long id);
    
}

