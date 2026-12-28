package com.opspilot.organization.repository;

import com.opspilot.organization.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {


    Optional<Organization> findByEmail(String email);

    Optional<Organization> findBySlug(String slug);

    boolean existsByEmail(String email);

    boolean existsBySlug(String slug);
}
