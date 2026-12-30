package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.*;
import org.yearup.repository.OrderLineItemRepository;
import org.yearup.repository.OrderRepository;

import java.time.LocalDateTime;

@Service
public class OrderService {
    private final OrderLineItemRepository orderLineItemRepository;
    private final OrderRepository orderRepository;

    public OrderService(OrderLineItemRepository orderLineItemRepository, OrderRepository orderRepository) {
        this.orderLineItemRepository = orderLineItemRepository;
        this.orderRepository = orderRepository;
    }

    public Order create(Profile profile, ShoppingCart cart) {
        //Create new order
        Order order = new Order();
        order.setUserId(profile.getUserId());
        order.setDate(LocalDateTime.now());
        order.setAddress(profile.getAddress());
        order.setCity(profile.getCity());
        order.setState(profile.getState());

        //Save order HERE so the table can be updated for the line items
        orderRepository.save(order);

        //Create every order line entity from ShoppingCart
        for (ShoppingCartItem item : cart.getItems().values()) {
            OrderLineItem lineItem = new OrderLineItem();
            lineItem.setOrderId(order.getOrderId());
            lineItem.setProductId(item.getProductId());
            lineItem.setSalesPrice(item.getLineTotal());
            lineItem.setQuantity(item.getQuantity());
            lineItem.setDiscount(item.getDiscount());
            orderLineItemRepository.save(lineItem);
        }

        //Return order
        return order;
    }
}
