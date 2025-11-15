package com.codingshuttle.ecommerce.airbnbapp.service;


import com.codingshuttle.ecommerce.airbnbapp.dto.BookingDto;
import com.codingshuttle.ecommerce.airbnbapp.dto.BookingRequest;
import com.codingshuttle.ecommerce.airbnbapp.dto.GuestDto;
import com.codingshuttle.ecommerce.airbnbapp.dto.HotelReportDto;
import com.stripe.model.Event;

import java.nio.file.AccessDeniedException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface BookingService {

    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

    String initiatePayments(Long bookingId);

    void cancelBooking(Long bookingId);


    void capturePayment(Event event);

    String getBookingStatus(Long bookingId);

    List<BookingDto> getAllBookingsByHotelId(Long hotelId) throws AccessDeniedException;

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate) throws AccessDeniedException;

    List<BookingDto> getMyBookings();
}
