package com.cts.bookingService.controller;

import com.cts.bookingService.dto.BookingDto;
import com.cts.bookingService.service.BookingService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/booking-api")
@AllArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    // Create Booking REST API
    @PostMapping("/bookings")
    public ResponseEntity<BookingDto> createBooking(@RequestBody BookingDto bookingDto) {
        BookingDto savedBooking = bookingService.createBooking(bookingDto);
        return new ResponseEntity<>(savedBooking, HttpStatus.CREATED);
    }

    // Get Booking by ID REST API
    @GetMapping("/bookings/{id}")
    public ResponseEntity<BookingDto> getBookingById(@PathVariable("id") UUID id) {
        BookingDto bookingDto = bookingService.getBookingById(id);
        return ResponseEntity.ok(bookingDto);
    }

    // Get All Bookings REST API
    @GetMapping("/bookings")
    public ResponseEntity<List<BookingDto>> getAllBookings() {
        List<BookingDto> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/bookings/user/{id}")
    public ResponseEntity<List<BookingDto>> getBookingByUserId(@PathVariable("id") UUID id) {
        List<BookingDto> bookingDto = bookingService.findByUserId(id);
        return ResponseEntity.ok(bookingDto);
    }

    @PatchMapping("/bookings/{id}")
    public ResponseEntity<BookingDto> patchBooking(@PathVariable("id") UUID id, @RequestBody Map<String, Object> updates) {
        BookingDto updatedBooking = bookingService.patchBooking(id, updates);
        return ResponseEntity.ok(updatedBooking);
    }

    // Update Booking REST API
    @PutMapping("/bookings/{id}")
    public ResponseEntity<BookingDto> updateBooking(@PathVariable("id") UUID id, @RequestBody BookingDto bookingDto) {
        BookingDto updatedBooking = bookingService.updateBooking(id, bookingDto);
        return ResponseEntity.ok(updatedBooking);
    }

    // Delete Booking REST API
    @DeleteMapping("/bookings/{id}")
    public ResponseEntity<String> deleteBooking(@PathVariable("id") UUID id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.ok("Booking deleted successfully!");
    }
}