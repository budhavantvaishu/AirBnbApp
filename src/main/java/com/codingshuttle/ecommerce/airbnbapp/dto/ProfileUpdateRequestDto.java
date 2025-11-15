package com.codingshuttle.ecommerce.airbnbapp.dto;


import com.codingshuttle.ecommerce.airbnbapp.entity.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProfileUpdateRequestDto {

    private String name;
    private LocalDate dateOfBirth;
    private Gender gender;
}
