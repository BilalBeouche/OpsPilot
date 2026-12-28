package com.opspilot.organization.service;


import com.opspilot.organization.entity.Organization;
import com.opspilot.organization.repository.OrganizationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;


    public OrganizationService(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    public List<Organization> findAll() {
        return organizationRepository.findAll();
    }

    public Optional<Organization> findById(Long id){
        return organizationRepository.findById(id);
    }

    public Organization save(Organization organization){
       return organizationRepository.save(organization);
    }

    public void deleteById(Long id){
        organizationRepository.deleteById(id);
    }

    public Optional<Organization> findByEmail(String email) {
        return organizationRepository.findByEmail(email);
    }

    public Optional<Organization> findBySlug(String slug) {
        return organizationRepository.findBySlug(slug);
    }

    public boolean existsByEmail(String email) {
        return organizationRepository.existsByEmail(email);
    }

    public boolean existsBySlug(String slug) {
        return organizationRepository.existsBySlug(slug);
    }
}
