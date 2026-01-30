package com.MyTask2.controller;

import java.util.List;

import com.MyTask2.entity.*;
import com.MyTask2.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController
{
    @Autowired
    private ProductService productService;

    @Autowired
    private CartService cartService;

    @Autowired
    private CartItemService cartItemService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    //Add new User
    @PostMapping("/adduser")
    public User addUser(@RequestBody User user)
    {
        user.setId(null);  // Ensure the ID is null for new user creation
        return userService.saveUser(user);
    }

    // View products by user
    @GetMapping("/products")
    public List<Product> viewProducts()
    {
        return productService.getAllProducts();
    }

    // Get or create cart for user
    @PostMapping("/cart/{userId}")
    public Cart getOrCreateCart(@PathVariable Integer userId)
    {
        return cartService.getOrCreateCart(userId);
    }

    //  Add to cart
    @PostMapping("/cartitem/add")
    public CartItem addCartItem(@RequestBody CartItem cartItem)
    {
        return cartItemService.addCartItem(cartItem);
    }

    // Update cart item
    @PutMapping("/cartitem/update")
    public CartItem updateCartItem(@RequestBody CartItem cartItem)
    {
        return cartItemService.updateCartItem(cartItem);
    }

    //  Remove cart item
    @DeleteMapping("/cartitem/remove/{cartItemId}")
    public String removeCartItem(@PathVariable Integer cartItemId)
    {
        cartItemService.removeCartItem(cartItemId);
        return "Cart item removed successfully";
    }

    //  Place order
    @PostMapping("/order/place")
    public String placeOrder(@RequestBody Order order)
    {
        if (cartItemService.getCartItemsByCartId(order.getCartId()).isEmpty())
        {
            return "Cart is empty. Cannot place order.";
        }
        return orderService.placeOrder(
                order.getUserId(),
                order.getCartId()
        );
    }

}
