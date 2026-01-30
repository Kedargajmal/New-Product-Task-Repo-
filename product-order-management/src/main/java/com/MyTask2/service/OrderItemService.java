package com.MyTask2.service;
import java.util.List;

import com.MyTask2.entity.OrderItem;
import com.MyTask2.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class OrderItemService
{
    @Autowired
    private OrderItemRepository orderItemRepository;

    public OrderItem saveOrderItem(OrderItem orderItem)
    {
        orderItem.setId(null);   // important for POST
        return orderItemRepository.save(orderItem);
    }

    public List<OrderItem> getOrderItemsByOrderId(Integer orderId)
    {
        return orderItemRepository.findByOrderId(orderId);
    }
}

