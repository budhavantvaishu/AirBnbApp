package com.codingshuttle.ecommerce.airbnbapp.repository;

import com.codingshuttle.ecommerce.airbnbapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
}
