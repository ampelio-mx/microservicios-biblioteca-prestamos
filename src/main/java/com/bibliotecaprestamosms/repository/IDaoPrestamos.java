package com.bibliotecaprestamosms.repository;

import com.bibliotecaprestamosms.domain.EntidadPrestamos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDaoPrestamos extends JpaRepository<EntidadPrestamos, Integer> {
}
