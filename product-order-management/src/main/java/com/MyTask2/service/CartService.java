package com.MyTask2.service;

import com.MyTask2.entity.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.MyTask2.repository.CartRepository;

@Service
public class CartService
{
    @Autowired
    private CartRepository cartRepository;

    // Method to get or create a cart for a user
    public Cart getOrCreateCart(Integer userId)
    {
        Cart cart = cartRepository.findByUserId(userId);

        if (cart == null)
        {
            cart = new Cart();
            cart.setUserId(userId);
            cartRepository.save(cart);
        }

        return cart;
    }
}

