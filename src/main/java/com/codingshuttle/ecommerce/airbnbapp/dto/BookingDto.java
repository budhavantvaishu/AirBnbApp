package com.codingshuttle.ecommerce.airbnbapp.dto;

import com.codingshuttle.ecommerce.airbnbapp.entity.Hotel;
import com.codingshuttle.ecommerce.airbnbapp.entity.Room;
import com.codingshuttle.ecommerce.airbnbapp.entity.User;
import com.codingshuttle.ecommerce.airbnbapp.entity.enums.BookingStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class BookingDto {

    private Long id;
    private Integer roomsCount;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private BookingStatus bookingStatus;
    private Set<GuestDto> guests;
    private BigDecimal amount;
}

