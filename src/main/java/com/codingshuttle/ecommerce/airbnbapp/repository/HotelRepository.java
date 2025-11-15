package com.codingshuttle.ecommerce.airbnbapp.repository;

import com.codingshuttle.ecommerce.airbnbapp.dto.BookingDto;
import com.codingshuttle.ecommerce.airbnbapp.entity.Booking;
import com.codingshuttle.ecommerce.airbnbapp.entity.Hotel;
import com.codingshuttle.ecommerce.airbnbapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel,Long> {
    List<Hotel> findByOwner(User user);



}
