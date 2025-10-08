package com.cts.bookingService.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {

    private UUID id;
    private UUID userId;
    private String userName;
    private String packageId;
    private String packageName;
    private LocalDate travelDate;
    private int numberOfTravelers;
    private double totalPrice;
    private ZonedDateTime bookingDate;
    private String status;
    private boolean insuranceSelected;
}