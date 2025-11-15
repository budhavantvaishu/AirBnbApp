package com.codingshuttle.ecommerce.airbnbapp.service;

import com.codingshuttle.ecommerce.airbnbapp.entity.Booking;

public interface CheckoutService {

    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);
}
