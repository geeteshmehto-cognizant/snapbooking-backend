package com.cts.packageService.appconfig;


import com.cts.packageService.dto.PackageDto;
import  com.cts.packageService.entity.Package;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper modelMapper = new ModelMapper();

        // This is the key part:
        // Define a specific mapping rule for updating a 'Package' entity from a 'PackageDto'.
        // It explicitly tells the mapper to skip the 'setId' method.
        modelMapper.createTypeMap(PackageDto.class,Package.class)
                .addMappings(mapper -> mapper.skip(Package::setId));

        return modelMapper;
    }
}
