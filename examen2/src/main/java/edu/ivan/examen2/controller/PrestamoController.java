package edu.ivan.examen2.controller;

import org.springframework.web.bind.annotation.RestController;

import edu.ivan.examen2.dtos.PrestamoRequestDTO;
import edu.ivan.examen2.dtos.PrestamoResponseDTO;
import edu.ivan.examen2.repositories.IPrestamoRepository;
import edu.ivan.examen2.service.implemented.PrestamoService;
import edu.ivan.examen2.service.interfaces.IPrestamoService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {
    @Autowired
        private IPrestamoService prestamoService;
        

@PostMapping()
public ResponseEntity<PrestamoResponseDTO> guardarPrestamo(@RequestBody PrestamoRequestDTO dto) {
    PrestamoResponseDTO dtoGuardado = prestamoService.crearPrestamo(dto);
    return new ResponseEntity<PrestamoResponseDTO>(null).ok(dtoGuardado);
}
@GetMapping()
public String listarPrestamos(@RequestParam String param) {
    return new String();
}
@GetMapping("/{id}")
public String encontrarPrestamoPorId(@PathVariable Long id) {
    return new String();
}
@PutMapping("/{id}")
public String putMethodName(@PathVariable Long id, @RequestBody String entity) {
    //TODO: process PUT request
    
    return entity;
}
@GetMapping("/usuario/{id}")
public String getMethodName(@PathVariable Long id) {
    return new String();
}


    








}
