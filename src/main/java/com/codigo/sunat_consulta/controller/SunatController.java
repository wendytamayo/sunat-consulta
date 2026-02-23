package com.codigo.sunat_consulta.controller;


import com.codigo.sunat_consulta.dto.CompanyResponse;
import com.codigo.sunat_consulta.dto.ConsultaResponse;
import com.codigo.sunat_consulta.service.SunatService;
import jakarta.validation.constraints.Pattern;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/sunat")
public class SunatController {

    private final SunatService service;

    public SunatController(SunatService service) {
        this.service = service;
    }

    @GetMapping("/ruc/{ruc}")
    public CompanyResponse consultarRuc(@PathVariable
                                            @Pattern(regexp="\\d{11}", message="RUC debe tener 11 dígitos")
                                            String ruc) {
        return service.consultarRuc(ruc);
    }


    @GetMapping("/ruc/{ruc}/consultas")
    public List<ConsultaResponse> historial(@PathVariable String ruc) {
        return service.getConsultas(ruc);
    }

}
