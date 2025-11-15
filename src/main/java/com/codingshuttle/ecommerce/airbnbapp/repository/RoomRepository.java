package com.codingshuttle.ecommerce.airbnbapp.repository;

import com.codingshuttle.ecommerce.airbnbapp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room,Long> {
}
