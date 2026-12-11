package edu.ivan.examen2.service.implemented;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import edu.ivan.examen2.dtos.PrestamoRequestDTO;
import edu.ivan.examen2.dtos.PrestamoResponseDTO;
import edu.ivan.examen2.entities.Prestamo;
import edu.ivan.examen2.repositories.IPrestamoRepository;
import edu.ivan.examen2.service.interfaces.IPrestamoService;
import jakarta.transaction.Transactional;

public class PrestamoService implements IPrestamoService{


    @Autowired 
    private IPrestamoRepository prestamorepo;

    @Override
    @Transactional
    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO pRDto) {

        Prestamo p = new Prestamo(pRDto.fecha(),pRDto.dias(),,);

        

        Prestamo pbd= prestamorepo.save(p);

        
        return new PrestamoResponseDTO(null, null, null, null, null)
    }

}

       
    
    