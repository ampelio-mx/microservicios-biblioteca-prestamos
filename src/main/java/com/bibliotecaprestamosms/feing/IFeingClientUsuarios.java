package com.bibliotecaprestamosms.feing;

import com.bibliotecaprestamosms.dto.DtoUsuariosResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="biblioteca-usuarios-ms")
public interface IFeingClientUsuarios {

    @GetMapping("/user/listar-por-id-feing/{idUsuario}")
    DtoUsuariosResponse consultarPorIdFeing(@PathVariable int idUsuario);
}
