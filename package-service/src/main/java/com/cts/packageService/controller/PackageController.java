package com.cts.packageService.controller;

import com.cts.packageService.dto.PackageDto;
import com.cts.packageService.service.PackageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/package-api")
@RequiredArgsConstructor // Injects dependencies via constructor
public class PackageController {

    private final PackageService packageService;

    /**
     * Endpoint to create a new travel package.
     * HTTP POST: /package-api/packages
     * @param packageDto The package data from the request body. @Valid triggers validation.
     * @return A ResponseEntity containing the created package and HTTP status 201 (Created).
     */
    @PostMapping("/packages")
    public ResponseEntity<PackageDto> createPackage(@Valid @RequestBody PackageDto packageDto) {
        PackageDto createdPackage = packageService.createPackage(packageDto);
        return new ResponseEntity<>(createdPackage, HttpStatus.CREATED);
    }

    /**
     * Endpoint to retrieve a list of all travel packages.
     * HTTP GET: /package-api/packages
     * @return A ResponseEntity containing a list of all packages and HTTP status 200 (OK).
     */
    @GetMapping("/packages")
    public ResponseEntity<List<PackageDto>> getAllPackages() {
        List<PackageDto> packages = packageService.getAllPackages();
        return ResponseEntity.ok(packages); // Shortcut for new ResponseEntity<>(packages, HttpStatus.OK)
    }

    /**
     * Endpoint to retrieve a single package by its ID.
     * HTTP GET: /package-api/packages/{id}
     * @param packageId The UUID of the package, passed in the URL path.
     * @return A ResponseEntity containing the found package and HTTP status 200 (OK).
     */
    @GetMapping("/packages/{id}")
    public ResponseEntity<PackageDto> getPackageById(@PathVariable("id") UUID packageId) {
        PackageDto packageDto = packageService.getPackageById(packageId);
        return ResponseEntity.ok(packageDto);
    }


    @GetMapping("/packages/agent/{id}")
    public ResponseEntity<List<PackageDto>> getByAgentId(@PathVariable("id") UUID packageId) {
        List<PackageDto> packageDto = packageService.getByAgentId(packageId);
        return ResponseEntity.ok(packageDto);
    }

    /**
     * Endpoint to update an existing travel package.
     * HTTP PUT: /package-api/packages/{id}
     * @param packageId The UUID of the package to update.
     * @param packageDto The updated package data from the request body.
     * @return A ResponseEntity containing the updated package and HTTP status 200 (OK).
     */
    @PutMapping("/packages/{id}")
    public ResponseEntity<PackageDto> updatePackage(
            @PathVariable("id") UUID packageId,
            @Valid @RequestBody PackageDto packageDto) {
        PackageDto updatedPackage = packageService.updatePackage(packageId, packageDto);
        return ResponseEntity.ok(updatedPackage);
    }

    /**
     * Endpoint to delete a travel package by its ID.
     * HTTP DELETE: /package-api/packages/{id}
     * @param packageId The UUID of the package to delete.
     * @return A ResponseEntity with HTTP status 204 (No Content) indicating successful deletion.
     */
    @DeleteMapping("/packages/{id}")
    public ResponseEntity<Void> deletePackage(@PathVariable("id") UUID packageId) {
        packageService.deletePackage(packageId);
        return ResponseEntity.noContent().build(); // Returns HTTP 204
    }
}