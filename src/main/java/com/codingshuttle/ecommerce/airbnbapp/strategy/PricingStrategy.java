package com.codingshuttle.ecommerce.airbnbapp.strategy;

import com.codingshuttle.ecommerce.airbnbapp.entity.Inventory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;




public interface PricingStrategy {


    BigDecimal  calculatePrice(Inventory inventory);
}
