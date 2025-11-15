package com.codingshuttle.ecommerce.airbnbapp.dto;


import com.codingshuttle.ecommerce.airbnbapp.entity.Hotel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelPriceDto {

    private Hotel hotel;
    private Double price;
}
