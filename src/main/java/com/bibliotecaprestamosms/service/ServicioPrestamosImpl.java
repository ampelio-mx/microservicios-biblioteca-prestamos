package com.bibliotecaprestamosms.service;

import com.bibliotecaprestamosms.domain.EntidadPrestamos;
import com.bibliotecaprestamosms.dto.DtoPrestamosRequest;
import com.bibliotecaprestamosms.dto.DtoPrestamosResponse;
import com.bibliotecaprestamosms.dto.DtoUsuariosResponse;
import com.bibliotecaprestamosms.feing.IFeingClientUsuarios;
import com.bibliotecaprestamosms.mapper.IMapperPrestamos;
import com.bibliotecaprestamosms.repository.IDaoPrestamos;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServicioPrestamosImpl implements IServicioPrestamos {

    @Autowired
    private IDaoPrestamos daoPrestamos;
    private IMapperPrestamos mapperPrestamos;
    private IFeingClientUsuarios feingClientUsuarios;
    private ServicioRabbitProducer servicioRabbitProducer;

    public ServicioPrestamosImpl(IDaoPrestamos daoPrestamos, @Qualifier("IMapperPrestamosImpl") IMapperPrestamos mapperPrestamos, IFeingClientUsuarios feingClientUsuarios, ServicioRabbitProducer servicioRabbitProducer) {
        this.daoPrestamos = daoPrestamos;
        this.mapperPrestamos = mapperPrestamos;
        this.feingClientUsuarios = feingClientUsuarios;
        this.servicioRabbitProducer = servicioRabbitProducer;
    }

    @Override
    public DtoPrestamosResponse guardarPrestamo(DtoPrestamosRequest dtoPrestamoRequest) {

        DtoUsuariosResponse dtoUsuariosResponse;
        //DtoUsuariosResponse dtoUsuariosResponse = feingClientUsuarios.consultarPorIdFeing(1);

        try{
            dtoUsuariosResponse = feingClientUsuarios.consultarPorIdFeing(1);
        }catch (FeignException.NotFound e){
            throw new RuntimeException("El usuario no existe", e);
        }catch (FeignException e){
            throw new RuntimeException("Error al consultar el microservicio de usuarios: " + e.status(), e);
        }

        System.out.println("Prestamos en Service, datos prestamo" + dtoPrestamoRequest);
        System.out.println("Los datos del usuario son " + dtoUsuariosResponse);
        EntidadPrestamos entidadPrestamos = mapperPrestamos.toEntidadPrestamos(dtoPrestamoRequest);
        EntidadPrestamos entidadPrestamosGuardada= daoPrestamos.save(entidadPrestamos);

        System.out.println("Entrando a service imp Mensaje Rabbit");
        servicioRabbitProducer.sendOrder("Hola desde rabbit: ");

        return mapperPrestamos.toDtoPrestamos(entidadPrestamosGuardada);
    }

    @Override
    public DtoPrestamosResponse consultarPrestamoPorId(int id) {
        EntidadPrestamos entidadPrestamos = daoPrestamos.findById(id).get();
        return mapperPrestamos.toDtoPrestamos(entidadPrestamos);
    }

    @Override
    public List<DtoPrestamosResponse> listarPrestamos() {
        List<EntidadPrestamos> listaEntidadPrestamos = daoPrestamos.findAll();
        List<DtoPrestamosResponse> dtoPrestamoResponses = new ArrayList<>();

        for(EntidadPrestamos entidadPrestamo : listaEntidadPrestamos) {
            DtoPrestamosResponse dtoPrestamosResponse = mapperPrestamos.toDtoPrestamos(entidadPrestamo);
            dtoPrestamoResponses.add(dtoPrestamosResponse);
        }
        return dtoPrestamoResponses;
    }

    @Override
    public DtoPrestamosResponse actualizarPrestamo(DtoPrestamosResponse dtoPrestamoResponse) {
        EntidadPrestamos entidadPrestamos = mapperPrestamos.toEntidadPrestamos(dtoPrestamoResponse);
        daoPrestamos.save(entidadPrestamos);
        return mapperPrestamos.toDtoPrestamos(entidadPrestamos);
    }

    @Override
    public Boolean eliminarPrestamo(int id) {
        if(daoPrestamos.existsById(id)) {
            daoPrestamos.deleteById(id);
            return true;
        }
        return false;
    }
}
