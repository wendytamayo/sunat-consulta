package com.codigo.sunat_consulta.config;

import com.codigo.sunat_consulta.dto.ProviderErrorResponse;
import com.codigo.sunat_consulta.exception.ProviderException;
import feign.Response;
import feign.codec.ErrorDecoder;
import com.fasterxml.jackson.databind.ObjectMapper;

public class FeignErrorDecoder implements ErrorDecoder {

    private final ObjectMapper mapper=new ObjectMapper();

    @Override
    public Exception decode(String methodKey, Response response){
        try{
            if(response.body()!= null){
                String body = new String(response.body().asInputStream().readAllBytes());
                ProviderErrorResponse err=mapper.readValue(body, ProviderErrorResponse.class);
                return new ProviderException(err.message());
            }
        }catch (Exception ignored){}
        if (response.status() ==401){
            return new ProviderException("Token inválido o expirado");
        }
        return new ProviderException("Proveedor SUNAT error status: " + response.status());
    }
}
