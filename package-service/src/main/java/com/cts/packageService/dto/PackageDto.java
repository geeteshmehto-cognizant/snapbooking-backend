package com.cts.packageService.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

import java.util.UUID;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PackageDto {

    private UUID id;


    private UUID agentId;

    @NotBlank(message = "Package name is required.")
    @Size(min = 3, max = 100, message = "Package name must be between 3 and 100 characters.")
    private String name;

    @NotBlank(message = "Destination is required.")
    private String destination;

    @NotBlank(message = "Duration is required.")
    private String duration;

    @NotNull(message = "Price cannot be null.")
    @Positive(message = "Price must be a positive value.")
    private Double price;

    @NotBlank(message = "Description is required.")
    @Size(max = 1000, message = "Description cannot exceed 1000 characters.")
    private String description;

    @NotBlank(message = "Image URL is required.")
    @URL(message = "A valid image URL is required.")
    private String imageUrl;
}
