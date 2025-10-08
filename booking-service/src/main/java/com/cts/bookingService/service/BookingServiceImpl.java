package com.cts.bookingService.service;

import com.cts.bookingService.dto.BookingDto;
import com.cts.bookingService.entity.Booking;
import com.cts.bookingService.exception.ResourceNotFoundException;
import com.cts.bookingService.repository.BookingRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final ModelMapper modelMapper;

    @Override
    public BookingDto createBooking(BookingDto bookingDto) {
        Booking booking = modelMapper.map(bookingDto, Booking.class);
        Booking savedBooking = bookingRepository.save(booking);
        return modelMapper.map(savedBooking, BookingDto.class);
    }

    @Override
    public BookingDto getBookingById(UUID id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
        return modelMapper.map(booking, BookingDto.class);
    }

    @Override
    public List<BookingDto> findByUserId(UUID id) {
        List<Booking> bookings = bookingRepository.findByUserId(id);

        return bookings.stream()
                .map(booking -> modelMapper.map(booking, BookingDto.class))
                .collect(Collectors.toList());

    }

    @Override
    public List<BookingDto> getAllBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        return bookings.stream()
                .map(booking -> modelMapper.map(booking, BookingDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public BookingDto updateBooking(UUID id, BookingDto bookingDto) {
        Booking existingBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        // Update fields
        existingBooking.setUserId(bookingDto.getUserId());
        existingBooking.setUserName(bookingDto.getUserName());
        existingBooking.setPackageId(bookingDto.getPackageId());
        existingBooking.setPackageName(bookingDto.getPackageName());
        existingBooking.setTravelDate(bookingDto.getTravelDate());
        existingBooking.setNumberOfTravelers(bookingDto.getNumberOfTravelers());
        existingBooking.setTotalPrice(bookingDto.getTotalPrice());
        existingBooking.setBookingDate(bookingDto.getBookingDate());
        existingBooking.setStatus(bookingDto.getStatus());
        existingBooking.setInsuranceSelected(bookingDto.isInsuranceSelected());

        Booking updatedBooking = bookingRepository.save(existingBooking);
        return modelMapper.map(updatedBooking, BookingDto.class);
    }

    // ADD THIS NEW METHOD IMPLEMENTATION
    @Override
    public BookingDto patchBooking(UUID id, Map<String, Object> updates) {
        Booking existingBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        // Check for the 'status' field in the request and update it
        if (updates.containsKey("status")) {
            Object statusValue = updates.get("status");
            if (statusValue instanceof String) {
                existingBooking.setStatus((String) statusValue);
            }
        }

        // You can add more fields to be patched here if needed
        // if (updates.containsKey("anotherField")) { ... }

        Booking patchedBooking = bookingRepository.save(existingBooking);
        return modelMapper.map(patchedBooking, BookingDto.class);
    }


    @Override
    public void deleteBooking(UUID id) {
        if (!bookingRepository.existsById(id)) {
            throw new ResourceNotFoundException("Booking not found with id: " + id);
        }
        bookingRepository.deleteById(id);
    }


}