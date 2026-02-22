package com.beautystore.dataaccess.adapter;

import com.beautystore.dataaccess.entity.ServiceOfferingEntity;
import com.beautystore.dataaccess.repository.ServiceOfferingJpaRepository;
import com.beautystore.domain.model.ServiceOffering;
import com.beautystore.domain.port.ServiceOfferingRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ServiceOfferingRepositoryAdapter implements ServiceOfferingRepositoryPort {

    private final ServiceOfferingJpaRepository jpaRepository;

    public ServiceOfferingRepositoryAdapter(ServiceOfferingJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<ServiceOffering> findByTenantId(String tenantId) {
        return jpaRepository.findByTenantId(tenantId).stream().map(this::toDomain).toList();
    }

    @Override
    public ServiceOffering save(ServiceOffering serviceOffering) {
        ServiceOfferingEntity entity = toEntity(serviceOffering);
        return toDomain(jpaRepository.save(entity));
    }

    private ServiceOffering toDomain(ServiceOfferingEntity entity) {
        return new ServiceOffering(
                entity.getId(),
                entity.getTenantId(),
                entity.getName(),
                entity.getDescription(),
                entity.getDurationMinutes(),
                entity.getPrice()
        );
    }

    private ServiceOfferingEntity toEntity(ServiceOffering serviceOffering) {
        ServiceOfferingEntity entity = new ServiceOfferingEntity();
        entity.setId(serviceOffering.id());
        entity.setTenantId(serviceOffering.tenantId());
        entity.setName(serviceOffering.name());
        entity.setDescription(serviceOffering.description());
        entity.setDurationMinutes(serviceOffering.durationMinutes());
        entity.setPrice(serviceOffering.price());
        return entity;
    }
}
