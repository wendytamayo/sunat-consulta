package com.codigo.sunat_consulta.mapper;

import com.codigo.sunat_consulta.dto.CompanyResponse;
import com.codigo.sunat_consulta.dto.SunatRucResponse;
import com.codigo.sunat_consulta.entity.Company;
import com.codigo.sunat_consulta.enums.CondicionDomicilio;
import com.codigo.sunat_consulta.enums.EstadoContribuyente;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public Company toEntity(SunatRucResponse r) {
        Company c = new Company();
        c.setRuc(r.numero_documento());
        c.setRazonSocial(r.razon_social());
        c.setEstado(EstadoContribuyente.from(r.estado()));
        c.setCondicion(CondicionDomicilio.from(r.condicion()));
        c.setDireccion(r.direccion());
        c.setUbigeo(r.ubigeo());
        c.setDistrito(r.distrito());
        c.setProvincia(r.provincia());
        c.setDepartamento(r.departamento());
        c.setEsAgenteRetencion(r.es_agente_retencion());
        c.setEsBuenContribuyente(r.es_buen_contribuyente());
        return c;
    }

    public CompanyResponse toResponse(Company c) {
        return new CompanyResponse(
                c.getRuc(),
                c.getRazonSocial(),
                c.getEstado().name(),
                c.getCondicion().name(),
                c.getDireccion(),
                c.getUbigeo(),
                c.getDepartamento(),
                c.getProvincia(),
                c.getDistrito(),
                c.isEsAgenteRetencion(),
                c.isEsBuenContribuyente()
        );
    }
}