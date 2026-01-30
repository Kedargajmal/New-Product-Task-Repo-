package com.MyTask2.service;

import java.time.LocalDateTime;
import java.util.List;

import com.MyTask2.entity.CartItem;
import com.MyTask2.entity.Order;
import com.MyTask2.entity.OrderItem;
import com.MyTask2.entity.Product;
import com.MyTask2.repository.CartItemRepository;
import com.MyTask2.repository.OrderItemRepository;
import com.MyTask2.repository.OrderRepository;
import com.MyTask2.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class OrderService
{
    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    // Place an order for the items in the cart
    public String placeOrder(Integer userId, Integer cartId)
    {
        List<CartItem> cartItems = cartItemRepository.findByCartId(cartId);

        for (CartItem item : cartItems)
        {
            Product product = productRepository.findById(item.getProductId()).orElse(null);

            if (product == null || product.getQuantity() < item.getQuantity())
            {
                throw new RuntimeException("Product out of stock");
            }

            product.setQuantity(product.getQuantity() - item.getQuantity());
            productRepository.save(product);
        }

        Order order = new Order(); // Create a new order
        order.setUserId(userId); // Set the user ID
        order.setOrderDate(LocalDateTime.now()); // Set the order date
        orderRepository.save(order); // Save the order to generate an ID

        for (CartItem item : cartItems) // Create order items for each cart item
        {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setProductId(item.getProductId());
            orderItem.setQuantity(item.getQuantity());
            orderItemRepository.save(orderItem);
        }

        return "Order placed successfully";
    }
}

