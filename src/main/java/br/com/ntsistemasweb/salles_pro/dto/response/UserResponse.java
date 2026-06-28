package br.com.ntsistemasweb.salles_pro.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import br.com.ntsistemasweb.salles_pro.enums.RoleUserEnum;

public record UserResponse(
        UUID id,
        String name,
        String email,
        RoleUserEnum role,
        UUID tenantId,
        Boolean active,
        String phone,
        String address,
        String avatar,
        String documentNumber,
        String documentType,
        LocalDate birthDate,
        String gender,
        LocalDateTime lastLogin,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
