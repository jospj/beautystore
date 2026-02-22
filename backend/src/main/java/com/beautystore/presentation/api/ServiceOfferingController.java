package com.beautystore.presentation.api;

import com.beautystore.domain.model.ServiceOffering;
import com.beautystore.service.ServiceOfferingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/service-offerings")
@Validated
public class ServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;

    public ServiceOfferingController(ServiceOfferingService serviceOfferingService) {
        this.serviceOfferingService = serviceOfferingService;
    }

    @GetMapping
    public List<ServiceOfferingResponse> list(@RequestHeader("X-Tenant-Id") String tenantId) {
        return serviceOfferingService.listByTenant(tenantId).stream()
                .map(ServiceOfferingResponse::fromDomain)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceOfferingResponse create(@RequestHeader("X-Tenant-Id") String tenantId,
                                          @Valid @RequestBody CreateServiceOfferingRequest request) {
        ServiceOffering created = serviceOfferingService.create(new ServiceOffering(
                null,
                tenantId,
                request.name(),
                request.description(),
                request.durationMinutes(),
                request.price()
        ));

        return ServiceOfferingResponse.fromDomain(created);
    }

    public record CreateServiceOfferingRequest(
            @NotBlank String name,
            @NotBlank String description,
            @NotNull @Min(5) Integer durationMinutes,
            @NotNull @DecimalMin("0.01") BigDecimal price
    ) {}

    public record ServiceOfferingResponse(
            Long id,
            String tenantId,
            String name,
            String description,
            Integer durationMinutes,
            BigDecimal price
    ) {
        static ServiceOfferingResponse fromDomain(ServiceOffering serviceOffering) {
            return new ServiceOfferingResponse(
                    serviceOffering.id(),
                    serviceOffering.tenantId(),
                    serviceOffering.name(),
                    serviceOffering.description(),
                    serviceOffering.durationMinutes(),
                    serviceOffering.price()
            );
        }
    }
}
