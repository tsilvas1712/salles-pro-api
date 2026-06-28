package br.com.ntsistemasweb.salles_pro.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.ntsistemasweb.salles_pro.dto.request.CreateTenantRequest;
import br.com.ntsistemasweb.salles_pro.dto.response.TenantResponse;
import br.com.ntsistemasweb.salles_pro.entity.Tenant;
import br.com.ntsistemasweb.salles_pro.mapper.TenantMapper;
import br.com.ntsistemasweb.salles_pro.repository.TenantRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TenantService {

    private final TenantRepository tenantRepository;
    private final TenantMapper tenantMapper;

    public TenantResponse create(CreateTenantRequest request) {
        Tenant tenant = tenantMapper.toEntity(request);

        if (tenantRepository.findByDocumentNumber(tenant.getDocumentNumber()).isPresent()) {
            throw new RuntimeException("Tenant with document number " + tenant.getDocumentNumber() + " already exists");
        }
        if (tenantRepository.findByEmail(tenant.getEmail()).isPresent()) {
            throw new RuntimeException("Tenant with email " + tenant.getEmail() + " already exists");
        }
        if (tenantRepository.findByPhone(tenant.getPhone()).isPresent()) {
            throw new RuntimeException("Tenant with phone " + tenant.getPhone() + " already exists");
        }

        tenant.setSlug(tenant.getName().toLowerCase().replace(" ", "-").replace(".", ""));
        if (tenantRepository.findBySlug(tenant.getSlug()).isPresent()) {
            throw new RuntimeException("Tenant with slug " + tenant.getSlug() + " already exists");
        }

        tenant.setActive(true);
        tenant.setCreatedAt(LocalDateTime.now());
        tenant.setUpdatedAt(LocalDateTime.now());

        return tenantMapper.toResponse(tenantRepository.save(tenant));
    }

    public List<TenantResponse> findAll() {
        return tenantMapper.toResponseList(tenantRepository.findAll());
    }
}
