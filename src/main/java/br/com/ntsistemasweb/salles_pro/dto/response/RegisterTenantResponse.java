package br.com.ntsistemasweb.salles_pro.dto.response;

public record RegisterTenantResponse(
        TenantResponse tenant,
        UserResponse user
) {
}
