package com.bibliotecaprestamosms.mapper;

import com.bibliotecaprestamosms.domain.EntidadPrestamos;
import com.bibliotecaprestamosms.dto.DtoPrestamosRequest;
import com.bibliotecaprestamosms.dto.DtoPrestamosResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IMapperPrestamos {

    DtoPrestamosResponse toDtoPrestamos(EntidadPrestamos entidadPrestamos);

    EntidadPrestamos toEntidadPrestamos(DtoPrestamosRequest dtoPrestamosRequest);
    EntidadPrestamos toEntidadPrestamos(DtoPrestamosResponse dtoPrestamosResponse);

}
