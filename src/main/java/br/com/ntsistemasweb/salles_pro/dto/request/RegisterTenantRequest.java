package br.com.ntsistemasweb.salles_pro.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterTenantRequest(
        @Valid @NotNull TenantData tenant,
        @Valid @NotNull AdminData admin
) {

    public record TenantData(
            @NotBlank @Size(max = 150) String name,
            @NotBlank @Size(max = 20) String documentNumber,
            @NotBlank @Email @Size(max = 150) String email,
            @NotBlank @Size(max = 20) String phone,
            @NotBlank @Size(max = 255) String address,
            @Size(max = 255) String logo,
            @Pattern(regexp = "^[a-z0-9-]+$", message = "slug must contain only lowercase letters, numbers and hyphens")
            @Size(max = 80) String slug
    ) {
    }

    public record AdminData(
            @NotBlank @Size(max = 150) String name,
            @NotBlank @Email @Size(max = 180) String email,
            @NotBlank
            @Pattern(regexp = "^(?=.*[A-Z])(?=.*\\d).{8,}$", message = "password must have at least 8 characters, 1 uppercase and 1 number")
            String password
    ) {
    }
}
