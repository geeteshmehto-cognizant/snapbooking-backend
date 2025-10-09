package com.cts.ReviewService.client;

import lombok.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "package-service", url = "${package.service.url:http://localhost:8201}")
public interface PackageClient {
    
    @GetMapping("/api/packages/{id}")
    PackageDTO getPackageById(@PathVariable UUID id);
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    class PackageDTO {
        private UUID packageId;
        private String packageName;
        private String description;
        private Double price;
    }
}