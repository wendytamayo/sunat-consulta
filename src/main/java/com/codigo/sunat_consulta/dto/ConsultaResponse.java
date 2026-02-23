package com.codigo.sunat_consulta.dto;

import java.time.LocalDateTime;

public record ConsultaResponse (
                                String rucConsultado,
                                String resultado,
                                String mensajeError,
                                Integer providerStatusCode,
                                LocalDateTime createdAt
) {
}
