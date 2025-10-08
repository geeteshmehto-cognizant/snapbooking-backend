package com.cts.packageService.service;

import com.cts.packageService.dto.PackageDto;

import java.util.List;
import java.util.UUID;

public interface PackageService {

    /**
     * Creates a new travel package.
     * @param packageDto The DTO containing the details of the package to create.
     * @return The created package details, including the server-generated ID.
     */
    PackageDto createPackage(PackageDto packageDto);

    /**
     * Retrieves a single package by its unique ID.
     * @param packageId The UUID of the package to retrieve.
     * @return The found package details.
     */
    PackageDto getPackageById(UUID packageId);

    /**
     * Retrieves a list of all available travel packages.
     * @return A list of all packages.
     */
    List<PackageDto> getAllPackages();

    /**
     * Updates an existing travel package.
     * @param packageId The UUID of the package to update.
     * @param packageDto The DTO containing the new details for the package.
     * @return The updated package details.
     */
    PackageDto updatePackage(UUID packageId, PackageDto packageDto);

    /**
     * Deletes a package by its unique ID.
     * @param packageId The UUID of the package to delete.
     */
    void deletePackage(UUID packageId);


    List<PackageDto> getByAgentId(UUID agentId);
}
