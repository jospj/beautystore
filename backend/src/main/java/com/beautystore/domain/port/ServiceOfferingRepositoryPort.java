package com.beautystore.domain.port;

import com.beautystore.domain.model.ServiceOffering;

import java.util.List;

public interface ServiceOfferingRepositoryPort {
    List<ServiceOffering> findByTenantId(String tenantId);
    ServiceOffering save(ServiceOffering serviceOffering);
}
