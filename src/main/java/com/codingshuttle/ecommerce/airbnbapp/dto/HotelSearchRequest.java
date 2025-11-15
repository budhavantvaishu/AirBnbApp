package com.codingshuttle.ecommerce.airbnbapp.dto;


import lombok.Data;
import org.springframework.data.jpa.convert.threeten.Jsr310JpaConverters;

import java.time.LocalDate;

@Data
public class HotelSearchRequest {

    private String city;
    private LocalDate startDate;
    private LocalDate endDate;

    private Integer roomsCount;
    private Integer page=0;
    private Integer Size=10;
}
