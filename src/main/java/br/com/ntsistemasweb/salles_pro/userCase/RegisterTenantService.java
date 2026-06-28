package br.com.ntsistemasweb.salles_pro.userCase;

import java.time.LocalDateTime;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.ntsistemasweb.salles_pro.dto.request.RegisterTenantRequest;
import br.com.ntsistemasweb.salles_pro.dto.request.RegisterTenantRequest.AdminData;
import br.com.ntsistemasweb.salles_pro.dto.request.RegisterTenantRequest.TenantData;
import br.com.ntsistemasweb.salles_pro.dto.response.RegisterTenantResponse;
import br.com.ntsistemasweb.salles_pro.dto.response.TenantResponse;
import br.com.ntsistemasweb.salles_pro.dto.response.UserResponse;
import br.com.ntsistemasweb.salles_pro.entity.Tenant;
import br.com.ntsistemasweb.salles_pro.entity.User;
import br.com.ntsistemasweb.salles_pro.enums.RoleUserEnum;
import br.com.ntsistemasweb.salles_pro.mapper.TenantMapper;
import br.com.ntsistemasweb.salles_pro.mapper.UserMapper;
import br.com.ntsistemasweb.salles_pro.repository.TenantRepository;
import br.com.ntsistemasweb.salles_pro.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegisterTenantService {

    private final TenantRepository tenantRepository;
    private final UserRepository userRepository;
    private final TenantMapper tenantMapper;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public RegisterTenantResponse register(RegisterTenantRequest request) {
        TenantData tenantData = request.tenant();
        AdminData adminData = request.admin();

        validateTenantUniqueness(tenantData);

        LocalDateTime now = LocalDateTime.now();
        String slug = resolveSlug(tenantData);

        Tenant tenant = new Tenant();
        tenant.setName(tenantData.name());
        tenant.setSlug(slug);
        tenant.setDocumentNumber(tenantData.documentNumber());
        tenant.setEmail(tenantData.email());
        tenant.setPhone(tenantData.phone());
        tenant.setAddress(tenantData.address());
        tenant.setLogo(tenantData.logo());
        tenant.setActive(true);
        tenant.setCreatedAt(now);
        tenant.setUpdatedAt(now);
        tenant = tenantRepository.save(tenant);

        User admin = new User();
        admin.setTenant(tenant);
        admin.setName(adminData.name());
        admin.setEmail(adminData.email());
        admin.setPasswordHash(passwordEncoder.encode(adminData.password()));
        admin.setRole(RoleUserEnum.ADMIN);
        admin.setActive(true);
        admin.setCreatedAt(now);
        admin.setUpdatedAt(now);
        admin = userRepository.save(admin);

        TenantResponse tenantResponse = tenantMapper.toResponse(tenant);
        UserResponse userResponse = userMapper.toResponse(admin);

        return new RegisterTenantResponse(tenantResponse, userResponse);
    }

    private void validateTenantUniqueness(TenantData tenantData) {
        if (tenantRepository.findByDocumentNumber(tenantData.documentNumber()).isPresent()) {
            throw new RuntimeException("Tenant with document number " + tenantData.documentNumber() + " already exists");
        }
        if (tenantRepository.findByEmail(tenantData.email()).isPresent()) {
            throw new RuntimeException("Tenant with email " + tenantData.email() + " already exists");
        }
        if (tenantRepository.findByPhone(tenantData.phone()).isPresent()) {
            throw new RuntimeException("Tenant with phone " + tenantData.phone() + " already exists");
        }

        String slug = resolveSlug(tenantData);
        if (tenantRepository.findBySlug(slug).isPresent()) {
            throw new RuntimeException("Tenant with slug " + slug + " already exists");
        }
    }

    private String resolveSlug(TenantData tenantData) {
        if (tenantData.slug() != null && !tenantData.slug().isBlank()) {
            return tenantData.slug();
        }
        return tenantData.name().toLowerCase().replace(" ", "-").replace(".", "");
    }
}
