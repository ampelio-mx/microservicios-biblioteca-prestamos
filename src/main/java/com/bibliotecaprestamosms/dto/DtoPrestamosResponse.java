package com.bibliotecaprestamosms.dto;

import java.time.LocalDate;

public class DtoPrestamosResponse {

    private int idPrestamo;
    private int idUsuario;
    private String libroPrestamo;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getLibroPrestamo() {
        return libroPrestamo;
    }

    public void setLibroPrestamo(String libroPrestamo) {
        this.libroPrestamo = libroPrestamo;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    @Override
    public String toString() {
        return "DtoPrestamosResponse{" +
                "idPrestamo=" + idPrestamo +
                ", idUsuario=" + idUsuario +
                ", libroPrestamo='" + libroPrestamo + '\'' +
                ", fechaPrestamo=" + fechaPrestamo +
                ", fechaDevolucion=" + fechaDevolucion +
                '}';
    }
}
