package com.bibliotecaprestamosms.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Data
@Table(name="prestamosbiblioteca")
public class EntidadPrestamos implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_prestamo")
    private int idPrestamo;
    @Column(name="id_usuario")
    private int idUsuario;
    @Column(name ="libro_prestamo")
    private String libroPrestamo;
    @Column(name="fecha_prestamo")
    private LocalDate fechaPrestamo;
    @Column(name="fecha_devolucion")
    private LocalDate fechaDevolucion;

}
