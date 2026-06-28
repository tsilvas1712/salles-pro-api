package br.com.ntsistemasweb.salles_pro.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.ntsistemasweb.salles_pro.entity.Tenant;

public interface TenantRepository extends JpaRepository<Tenant, UUID> {

    Optional<Tenant> findBySlug(String slug);
    Optional<Tenant> findByDocumentNumber(String documentNumber);
    Optional<Tenant> findByEmail(String email);
    Optional<Tenant> findByPhone(String phone);
    Optional<Tenant> findByAddress(String address);
    Optional<Tenant> findByLogo(String logo);
    Optional<Tenant> findByActive(Boolean active);

}
