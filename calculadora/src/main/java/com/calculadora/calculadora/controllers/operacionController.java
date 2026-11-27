package com.calculadora.calculadora.controllers;

import com.calculadora.calculadora.services.operacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class operacionController {

    //Utilizamos el autowired para crear un nuevo servicio (operacionService operacionService = new operacionService)
    @Autowired
    operacionService operacionService;

    @GetMapping("/calculadora/{operacion}/{numero1}/{numero2}")
    public ResponseEntity<Float> calcular(
            @PathVariable String operacion,
            @PathVariable Float num1,
            @PathVariable Float num2
    ){
        return ResponseEntity.ok(operacionService.calcular(operacion,num1,num2));
    }
}
