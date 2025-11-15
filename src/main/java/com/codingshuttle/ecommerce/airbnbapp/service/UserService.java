package com.codingshuttle.ecommerce.airbnbapp.service;

import com.codingshuttle.ecommerce.airbnbapp.dto.ProfileUpdateRequestDto;
import com.codingshuttle.ecommerce.airbnbapp.dto.UserDto;
import com.codingshuttle.ecommerce.airbnbapp.entity.User;



public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
