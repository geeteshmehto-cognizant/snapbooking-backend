package com.cts.packageService.service;


import com.cts.packageService.dto.PackageDto;
import com.cts.packageService.entity.Package;

import com.cts.packageService.repository.PackageRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PackageServiceImpl implements PackageService {

    private final PackageRepository packageRepository;
    private final ModelMapper modelMapper;

    @Override
    public PackageDto createPackage(PackageDto packageDto) {

        Package packageEntity = modelMapper.map(packageDto, Package.class);
        Package savedPackage = packageRepository.save(packageEntity);
        return modelMapper.map(savedPackage, PackageDto.class);
    }

    @Override
    public PackageDto getPackageById(UUID packageId) {

        Package packageEntity = packageRepository.findById(packageId)
                .orElseThrow(() -> new EntityNotFoundException("Package not found with id: " + packageId));
        return modelMapper.map(packageEntity, PackageDto.class);
    }

    @Override
    public List<PackageDto> getAllPackages() {
        return packageRepository.findAll()
                .stream()
                .map(pkg -> modelMapper.map(pkg, PackageDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public PackageDto updatePackage(UUID packageId, PackageDto packageDto) {
        // 1. Fetch the existing entity from the database.
        Package existingPackage = packageRepository.findById(packageId)
                .orElseThrow(() -> new EntityNotFoundException("Package not found with id: " + packageId));

        // 2. This mapping is now safe because the ModelMapper configuration
        //    will prevent it from overwriting the existingPackage's ID.
        modelMapper.map(packageDto, existingPackage);

        // 3. Save the updated entity.
        Package updatedPackage = packageRepository.save(existingPackage);

        // 4. Return the result as a DTO.
        return modelMapper.map(updatedPackage, PackageDto.class);
    }

    @Override
    public void deletePackage(UUID packageId) {
        if (!packageRepository.existsById(packageId)) {
            throw new EntityNotFoundException("Package not found with id: " + packageId);
        }
        packageRepository.deleteById(packageId);
    }

    @Override
    public List<PackageDto> getByAgentId(UUID agentId) {
        List<Package> packageRepositoryByAgentId = packageRepository.getByAgentId(agentId);

        return packageRepositoryByAgentId.stream()
                .map(pkg -> modelMapper.map(pkg, PackageDto.class))
                .collect(Collectors.toList());

    }
}