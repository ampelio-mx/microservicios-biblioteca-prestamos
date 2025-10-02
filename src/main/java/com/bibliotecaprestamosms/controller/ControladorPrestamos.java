package com.bibliotecaprestamosms.controller;

import com.bibliotecaprestamosms.dto.DtoPrestamosRequest;
import com.bibliotecaprestamosms.dto.DtoPrestamosResponse;
import com.bibliotecaprestamosms.service.IServicioPrestamos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prestamos")
public class ControladorPrestamos {

    @Autowired
    private IServicioPrestamos servicioPrestamos;

    public ControladorPrestamos(IServicioPrestamos servicioPrestamos) {
        this.servicioPrestamos = servicioPrestamos;
    }

    @PostMapping("/guardar-prestamo")
    public ResponseEntity<?> guardarPrestamo(@RequestBody DtoPrestamosRequest dtoPrestamo) {
        try{
            DtoPrestamosResponse dtoPrestamoResponse = servicioPrestamos.guardarPrestamo(dtoPrestamo);
            return ResponseEntity.ok(dtoPrestamoResponse);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al guardar los datos del prestamo" + e.getMessage());
        }
    }

    @GetMapping("/listar-por-id-prestamo/{idPrestamo}")
    public ResponseEntity<?> consultarPrestamoPorId(@PathVariable int idPrestamo) {

        try{
            DtoPrestamosResponse dtoPrestamosResponse = servicioPrestamos.consultarPrestamoPorId(idPrestamo);
            return ResponseEntity.ok(dtoPrestamosResponse);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al consultar los datos del producto" + e.getMessage());
        }
    }
}

