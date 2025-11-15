package com.codingshuttle.ecommerce.airbnbapp.repository;

import com.codingshuttle.ecommerce.airbnbapp.entity.Guest;
import com.codingshuttle.ecommerce.airbnbapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<Guest,Long> {
    List<Guest> findByUser(User user);
}
