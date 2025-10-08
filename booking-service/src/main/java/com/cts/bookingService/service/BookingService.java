package com.cts.bookingService.service;


import com.cts.bookingService.dto.BookingDto;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface BookingService {
    BookingDto createBooking(BookingDto bookingDto);
    BookingDto getBookingById(UUID id);
    List<BookingDto> findByUserId(UUID id);
    List<BookingDto> getAllBookings();
    BookingDto updateBooking(UUID id, BookingDto bookingDto);
    BookingDto patchBooking(UUID id, Map<String, Object> updates);
    void deleteBooking(UUID id);
}