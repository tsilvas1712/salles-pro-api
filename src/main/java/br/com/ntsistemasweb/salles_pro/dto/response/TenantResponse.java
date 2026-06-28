package br.com.ntsistemasweb.salles_pro.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record TenantResponse(
        UUID id,
        String name,
        String slug,
        String documentNumber,
        String email,
        String phone,
        String address,
        String logo,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
