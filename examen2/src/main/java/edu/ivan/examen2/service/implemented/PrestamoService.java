package edu.ivan.examen2.service.implemented;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ivan.examen2.dtos.PrestamoRequestDTO;
import edu.ivan.examen2.dtos.PrestamoResponseDTO;
import edu.ivan.examen2.entities.Libro;
import edu.ivan.examen2.entities.Prestamo;
import edu.ivan.examen2.entities.Usuario;
import edu.ivan.examen2.repositories.ILibroRepository;
import edu.ivan.examen2.repositories.IPrestamoRepository;
import edu.ivan.examen2.repositories.IUsuarioRepository;
import edu.ivan.examen2.service.interfaces.IPrestamoService;
import jakarta.transaction.Transactional;

@Service
public class PrestamoService implements IPrestamoService{


    @Autowired 
    private IPrestamoRepository prestamoRepo;

    @Autowired
    private IUsuarioRepository usuarioRepo;

    @Autowired
    private ILibroRepository libroRepo;

    @Override
    @Transactional
    public PrestamoResponseDTO crearPrestamo(PrestamoRequestDTO pRDto) {
        Optional<Usuario> optUsuario = usuarioRepo.findById(pRDto.usuarioId());
        Usuario u = optUsuario.get();
        Optional<Libro> optLibro = libroRepo.findById(pRDto.libroId());
        Libro l = optLibro.get();
        
        Prestamo p = new Prestamo(pRDto.fecha(),pRDto.dias(),u,l);


        Prestamo pbd= prestamoRepo.save(p);
        
        return new PrestamoResponseDTO(pbd.getId(),pbd.getUsuario().getNombre() ,pbd.getLibro().getTitulo(), pbd.getFecha(), pbd.getDias());
        
    }

    @Override
    public List<PrestamoResponseDTO> listarPrestamosPorUsuario(Long id) {
        
        Optional<Usuario> optUsuario = usuarioRepo.findById(id);
        Usuario u = optUsuario.get();
        
        List<PrestamoResponseDTO> listaPrestamos =new ArrayList<>();
        for (PrestamoResponseDTO prestamoResponseDTO : listaPrestamos) {
            listaPrestamos.add(prestamoResponseDTO);
        }
       
        

        return null;
        
    }
    

}

       
    
    