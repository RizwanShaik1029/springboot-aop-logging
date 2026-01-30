package com.srb.aecom.AEcom.controller;
import java.util.List;
import com.srb.aecom.AEcom.model.dto.OrderRequest;
import com.srb.aecom.AEcom.model.dto.OrderResponse;
import com.srb.aecom.AEcom.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController
{
    @Autowired
    private OrderService service;

    @PostMapping("/orders/place")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest orderRequest)
    {
        OrderResponse orderResponse = service.placeOrder(orderRequest);
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
    }
    @GetMapping("orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders()
    {
        List<OrderResponse> orderResponses = service.getAllOrders();
        return new ResponseEntity<>(orderResponses,HttpStatus.OK);
    }

}
