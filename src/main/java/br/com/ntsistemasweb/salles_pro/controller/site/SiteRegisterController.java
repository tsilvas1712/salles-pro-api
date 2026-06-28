package br.com.ntsistemasweb.salles_pro.controller.site;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.ntsistemasweb.salles_pro.dto.request.RegisterTenantRequest;
import br.com.ntsistemasweb.salles_pro.dto.response.RegisterTenantResponse;
import br.com.ntsistemasweb.salles_pro.userCase.RegisterTenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/site")
@RequiredArgsConstructor
public class SiteRegisterController {

    private final RegisterTenantService registerTenantService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterTenantRequest request) {
        try {
            RegisterTenantResponse response = registerTenantService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        }
    }
}
