package com.codigo.sunat_consulta.service;

import com.codigo.sunat_consulta.client.SunatClient;
import com.codigo.sunat_consulta.dto.CompanyResponse;
import com.codigo.sunat_consulta.dto.ConsultaResponse;
import com.codigo.sunat_consulta.dto.SunatRucResponse;
import com.codigo.sunat_consulta.entity.Company;
import com.codigo.sunat_consulta.entity.Consulta;
import com.codigo.sunat_consulta.enums.ResultadoConsulta;
import com.codigo.sunat_consulta.exception.BadRequestException;
import com.codigo.sunat_consulta.exception.ProviderException;
import com.codigo.sunat_consulta.mapper.CompanyMapper;
import com.codigo.sunat_consulta.repository.CompanyRepository;
import com.codigo.sunat_consulta.repository.ConsultaRepository;
import feign.FeignException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SunatService {

    private final SunatClient client;
    private final CompanyRepository companyRepo;
    private final ConsultaRepository consultaRepo;
    private final CompanyMapper mapper;

    public SunatService(SunatClient client, CompanyRepository companyRepo, ConsultaRepository consultaRepo, CompanyMapper mapper) {
        this.client = client;
        this.companyRepo = companyRepo;
        this.consultaRepo = consultaRepo;
        this.mapper = mapper;
    }

    @Transactional
    public CompanyResponse consultarRuc(String ruc) {

        if (!ruc.matches("\\d{11}")) {
            throw new BadRequestException("RUC debe tener exactamente 11 dígitos");
        }

        try {
            SunatRucResponse response = client.getRuc(ruc);

            Company companyDB = companyRepo.findByRuc(ruc).orElse(null);
            Company mapped = mapper.toEntity(response);

            if (companyDB != null) {
                mapped.setId(companyDB.getId());
                mapped.setCreatedAt(companyDB.getCreatedAt());
            }

            Company saved = companyRepo.save(mapped);

            Consulta consulta = new Consulta();
            consulta.setRucConsultado(ruc);
            consulta.setResultado(ResultadoConsulta.SUCCESS);
            consulta.setCompany(saved);
            consultaRepo.save(consulta);

            return mapper.toResponse(saved);

        } catch (FeignException e) {

            Consulta consulta = new Consulta();
            consulta.setRucConsultado(ruc);
            consulta.setResultado(ResultadoConsulta.ERROR);
            consulta.setProviderStatusCode(e.status());
            consulta.setMensajeError(e.getMessage());
            consulta.setCompany(null);
            consultaRepo.save(consulta);

            throw new ProviderException("Error SUNAT: " + e.status());
        }
    }

    public List<Consulta> historial(String ruc) {
        return consultaRepo.findByRucConsultadoOrderByCreatedAtDesc(ruc);
    }

    public List<ConsultaResponse> getConsultas(String ruc) {

        return consultaRepo.findByRucConsultadoOrderByCreatedAtDesc(ruc)
                .stream()
                .map(c -> new ConsultaResponse(
                        c.getRucConsultado(),
                        c.getResultado().name(),
                        c.getMensajeError(),
                        c.getProviderStatusCode(),
                        c.getCreatedAt()
                ))
                .toList();
    }
}
