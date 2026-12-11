package edu.ivan.examen2.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {
@PostMapping()
public String crearPrestamo(@RequestBody String param) {
    
    
    return new String();
}
@GetMapping()
public String listarPrestamos(@RequestParam String param) {
    return new String();
}
@GetMapping("/{id}")
public String getMethodName(@RequestParam Long id   @PathVariable(value = "id")) {
    return new String();
}






}
