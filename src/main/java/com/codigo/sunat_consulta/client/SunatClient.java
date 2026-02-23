package com.codigo.sunat_consulta.client;

import com.codigo.sunat_consulta.dto.SunatRucResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "sunatClient", url = "${decolecta.base-url}")
public interface SunatClient {

    @GetMapping("/v1/sunat/ruc")
    SunatRucResponse getRuc(@RequestParam("numero") String ruc);
}
