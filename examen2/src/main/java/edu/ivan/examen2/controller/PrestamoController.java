package edu.ivan.examen2.controller;

import org.springframework.web.bind.annotation.RestController;

import edu.ivan.examen2.dtos.PrestamoRequestDTO;
import edu.ivan.examen2.service.implemented.PrestamoService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {
@PostMapping()
public String SavePrestamo(@RequestBody PrestamoRequestDTO dto) {
    


    
    
    return new String();
}
@GetMapping()
public String listPrestamos(@RequestParam String param) {
    return new String();
}
@GetMapping()
public String ee(@RequestParam String param) {
    return new String();
}








}
