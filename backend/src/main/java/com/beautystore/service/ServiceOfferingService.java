package com.beautystore.service;

import com.beautystore.domain.model.ServiceOffering;
import com.beautystore.domain.port.ServiceOfferingRepositoryPort;
import com.beautystore.security.tenant.TenantContext;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class ServiceOfferingService {

    private final ServiceOfferingRepositoryPort repository;

    public ServiceOfferingService(ServiceOfferingRepositoryPort repository) {
        this.repository = repository;
    }

    public List<ServiceOffering> listByCurrentTenant() {
        return repository.findByTenantId(requireTenantId());
    }

    public ServiceOffering create(ServiceOffering serviceOffering) {
        return repository.save(new ServiceOffering(
                serviceOffering.id(),
                requireTenantId(),
                serviceOffering.name(),
                serviceOffering.description(),
                serviceOffering.durationMinutes(),
                serviceOffering.price()
        ));
    }

    private String requireTenantId() {
        String tenantId = TenantContext.getTenantId();
        if (!StringUtils.hasText(tenantId)) {
            throw new IllegalStateException("No tenant context found for request");
        }
        return tenantId;
    }
}
