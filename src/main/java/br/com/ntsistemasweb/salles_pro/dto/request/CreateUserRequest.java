package br.com.ntsistemasweb.salles_pro.dto.request;

import java.time.LocalDate;
import java.util.UUID;

import br.com.ntsistemasweb.salles_pro.enums.RoleUserEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotNull UUID tenantId,
        @NotBlank @Size(max = 150) String name,
        @NotBlank @Email @Size(max = 180) String email,
        @NotBlank
        @Pattern(regexp = "^(?=.*[A-Z])(?=.*\\d).{8,}$", message = "password must have at least 8 characters, 1 uppercase and 1 number")
        String password,
        @NotNull RoleUserEnum role,
        @Size(max = 20) String phone,
        @Size(max = 255) String address,
        @Size(max = 20) String documentNumber,
        @Pattern(regexp = "^(CPF|CNPJ|RG|CNH)$", message = "documentType must be CPF, CNPJ, RG or CNH")
        String documentType,
        LocalDate birthDate,
        @Pattern(regexp = "^(MALE|FEMALE|OTHER)$", message = "gender must be MALE, FEMALE or OTHER")
        String gender
) {
}
