package com.srb.aecom.AEcom.service;

import com.srb.aecom.AEcom.model.Order;
import com.srb.aecom.AEcom.model.OrderItem;
import com.srb.aecom.AEcom.model.Product;
import com.srb.aecom.AEcom.model.dto.OrderItemRequest;
import com.srb.aecom.AEcom.model.dto.OrderItemResponse;
import com.srb.aecom.AEcom.model.dto.OrderRequest;
import com.srb.aecom.AEcom.model.dto.OrderResponse;
import com.srb.aecom.AEcom.repository.OrderRepo;
import com.srb.aecom.AEcom.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private ProductRepo productRepo;

    public OrderResponse placeOrder(OrderRequest orderRequest) {
        Order order = new Order();
        String orderId = "ORD"+ UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());
        List<OrderItem> orderItems = new ArrayList<>();
        for(OrderItemRequest items : orderRequest.items())
        {
            Product product = productRepo.findById(items.productId()).orElseThrow(()->new RuntimeException("PRODUCT NOT FOund"));
            product.setStockQuantity(product.getStockQuantity()-items.quantity());
            productRepo.save(product);
            OrderItem orderItem = OrderItem.builder().
                    product(product).
                    quantity(items.quantity()).
                    totalPrice(product.getPrice().multiply(BigDecimal.valueOf(items.quantity()))).
                    order(order).build();
            orderItems.add(orderItem);

        }
        order.setItems(orderItems);
        Order savedOrder = orderRepo.save(order);


        List<OrderItemResponse> orderRes = new ArrayList<>();
        for(OrderItem items : order.getItems())
        {
            OrderItemResponse res = new OrderItemResponse(
                    items.getProduct().getName(),
                    items.getQuantity(),
                    items.getTotalPrice()
            );
            orderRes.add(res);
        }

        OrderResponse response = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                orderRes
        );


        return response;

    }

    public List<OrderResponse> getAllOrders() {

        List<Order> orders = orderRepo.findAll();
        List<OrderResponse> response = new ArrayList<>();


        for(Order order : orders)
        {
            List<OrderItemResponse> orderItemResponses = new ArrayList<>();
            for(OrderItem items :order.getItems())
            {
                OrderItemResponse res = new OrderItemResponse(
                        items.getProduct().getName(),
                        items.getQuantity(),
                        items.getTotalPrice()
                );
                orderItemResponses.add(res);
            }

            OrderResponse res = new OrderResponse(
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getEmail(),
                    order.getStatus(),
                    order.getOrderDate(),
                    orderItemResponses
            );
            response.add(res);
        }

        return response;
    }
}
