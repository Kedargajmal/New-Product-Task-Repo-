package com.MyTask2.service;


import java.util.List;

import com.MyTask2.entity.CartItem;
import com.MyTask2.repository.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class CartItemService
{
    @Autowired
    private CartItemRepository cartItemRepository;

    public CartItem addCartItem(CartItem cartItem)
    {
        cartItem.setId(null);
        return cartItemRepository.save(cartItem);
    }

    public List<CartItem> getCartItemsByCartId(Integer cartId)
    {
        return cartItemRepository.findByCartId(cartId);
    }

    // UPDATE CART ITEM
    public CartItem updateCartItem(CartItem cartItem)
    {
        return cartItemRepository.save(cartItem);
    }

    // DELETE CART ITEM
    public void removeCartItem(Integer cartItemId)
    {
        cartItemRepository.deleteById(cartItemId);
    }
}
