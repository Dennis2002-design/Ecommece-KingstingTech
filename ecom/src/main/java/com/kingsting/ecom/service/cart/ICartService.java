package com.kingsting.ecom.service.cart;

import com.kingsting.ecom.model.Cart;

import java.math.BigDecimal;

public interface ICartService {
    Cart getCart(Long id);
    void clearCart(Long id);
    BigDecimal getTotalAmount(Long id);

    Long initializeNewCart();
}
