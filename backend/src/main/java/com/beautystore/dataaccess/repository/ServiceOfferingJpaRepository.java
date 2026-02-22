package com.beautystore.dataaccess.repository;

import com.beautystore.dataaccess.entity.ServiceOfferingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceOfferingJpaRepository extends JpaRepository<ServiceOfferingEntity, Long> {
    List<ServiceOfferingEntity> findByTenantId(String tenantId);
}
