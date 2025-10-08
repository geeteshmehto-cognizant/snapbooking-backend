package com.cts.packageService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "packages") // Specifies the table name in the database
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Package {

    /**
     * The unique identifier for the package.
     * It's automatically generated as a UUID by the persistence provider.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * The identifier for the agent associated with this package.
     */

    private UUID agentId;

    /**
     * The name of the travel package.
     */
    @Column(nullable = false)
    private String name;

    /**
     * The travel destination.
     */
    private String destination;

    /**
     * The duration of the trip (e.g., "7 Days / 6 Nights").
     */
    private String duration;

    /**
     * The price of the package. Using Double for potential decimal values.
     */
    @Column(nullable = false)
    private Double price;

    /**
     * A detailed description of the package.
     * Using a larger column length to accommodate longer text.
     */
    @Column(length = 1024)
    private String description;

    /**
     * The URL for the package's representative image.
     */
    private String imageUrl;
}