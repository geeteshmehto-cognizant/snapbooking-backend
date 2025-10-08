package com.cts.packageService.repository;

import com.cts.packageService.dto.PackageDto;
import com.cts.packageService.entity.Package;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PackageRepository extends JpaRepository<Package, UUID> {

    List<Package> getByAgentId(UUID id);
}
