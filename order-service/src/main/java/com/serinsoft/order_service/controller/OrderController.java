package com.serinsoft.order_service.controller;

import com.serinsoft.order_service.dto.CreateOrderRequest;
import com.serinsoft.order_service.dto.OrderDto;
import com.serinsoft.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @PostMapping
    public ResponseEntity<OrderDto> create(@RequestBody CreateOrderRequest request){
        OrderDto orderDto = orderService.createOrder(request);
        return ResponseEntity.ok(orderDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getById(@PathVariable(name = "id") Long id){
        OrderDto orderDto = orderService.getOrderById(id);
        return ResponseEntity.ok(orderDto);
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getAll(){
        List<OrderDto> orderDtoList = orderService.findAll();
        return ResponseEntity.ok(orderDtoList);
    }

}
