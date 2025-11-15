package com.codingshuttle.ecommerce.airbnbapp.dto;


import com.codingshuttle.ecommerce.airbnbapp.entity.HotelContactInfo;
import com.codingshuttle.ecommerce.airbnbapp.entity.Room;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;


    @Data
    public class HotelDto {
        private Long id;
        private String name;
        private String city;
        private String[] photos;
        private String[] amenities;
        private HotelContactInfo contactInfo;
        private Boolean active;
    }







