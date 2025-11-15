package com.codingshuttle.ecommerce.airbnbapp.service;

import com.codingshuttle.ecommerce.airbnbapp.dto.GuestDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface GuestService {
    List<GuestDto> getAllGuests() ;


    void updateGuest(Long guestId, GuestDto guestDto);

    void deleteGuest(Long guestId);

    GuestDto addNewGuest(GuestDto guestDto);
}
