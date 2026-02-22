package com.beautystore.service;

import com.beautystore.domain.model.ServiceOffering;
import com.beautystore.domain.port.ServiceOfferingRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceOfferingService {

    private final ServiceOfferingRepositoryPort repository;

    public ServiceOfferingService(ServiceOfferingRepositoryPort repository) {
        this.repository = repository;
    }

    public List<ServiceOffering> listByTenant(String tenantId) {
        return repository.findByTenantId(tenantId);
    }

    public ServiceOffering create(ServiceOffering serviceOffering) {
        return repository.save(serviceOffering);
    }
}
