package com.codingshuttle.ecommerce.airbnbapp.util;

import com.codingshuttle.ecommerce.airbnbapp.entity.User;
import org.springframework.security.core.context.SecurityContextHolder;

public class AppUtils {

    public static  User  getCurrentUser(){
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
