package com.codigo.sunat_consulta.dto;

public record CompanyResponse( String ruc,
                               String razonSocial,
                               String estado,
                               String condicion,
                               String direccion,
                               String ubigeo,
                               String departamento,
                               String provincia,
                               String distrito,
                               boolean esAgenteRetencion,
                               boolean esBuenContribuyente) {
}
