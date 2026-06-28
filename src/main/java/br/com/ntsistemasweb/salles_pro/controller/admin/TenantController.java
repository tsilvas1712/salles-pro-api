package br.com.ntsistemasweb.salles_pro.controller.admin;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.ntsistemasweb.salles_pro.dto.request.CreateTenantRequest;
import br.com.ntsistemasweb.salles_pro.dto.response.TenantResponse;
import br.com.ntsistemasweb.salles_pro.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/tenants")
@RequiredArgsConstructor
class TenantController {

    private final TenantService tenantService;

    @GetMapping
    public List<TenantResponse> getTenants() {
        return tenantService.findAll();
    }

    @PostMapping
    public ResponseEntity<?> createTenant(@Valid @RequestBody CreateTenantRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(tenantService.create(request));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }
}
