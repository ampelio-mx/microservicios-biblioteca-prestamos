package com.bibliotecaprestamosms.service;

import com.bibliotecaprestamosms.dto.DtoPrestamosRequest;
import com.bibliotecaprestamosms.dto.DtoPrestamosResponse;
import com.bibliotecaprestamosms.repository.IDaoPrestamos;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface IServicioPrestamos {

   DtoPrestamosResponse guardarPrestamo(DtoPrestamosRequest dtoPrestamoRequest);

   DtoPrestamosResponse consultarPrestamoPorId(int id);
   List<DtoPrestamosResponse> listarPrestamos();

   DtoPrestamosResponse actualizarPrestamo(DtoPrestamosResponse dtoPrestamoResponse);

   Boolean eliminarPrestamo(int id);
}
