package com.serinsoft.order_service.service;

import com.serinsoft.order_service.client.ProductClient;
import com.serinsoft.order_service.dto.CreateOrderRequest;
import com.serinsoft.order_service.dto.OrderDto;
import com.serinsoft.order_service.dto.ProductDto;
import com.serinsoft.order_service.dto.StockDelta;
import com.serinsoft.order_service.entity.Order;
import com.serinsoft.order_service.excepitons.InsufficientStockException;
import com.serinsoft.order_service.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    @Transactional
    public OrderDto createOrder(CreateOrderRequest request) {

        //Hata durumunda error decoder çalışacak
        ProductDto productDto = productClient.getProductById(request.productId());

        if (productDto.stock() < request.quantity()) {
            throw new InsufficientStockException("Not Enough Stock", HttpStatus.CONFLICT);
        }

        productClient.adjustStock(request.productId(), new StockDelta(-request.quantity()));

        Order order = Order.builder()
                .productId(request.productId())
                .quantity(request.quantity())
                .unitPrice(productDto.price())
                .status("CREATED")
                .createdAt(System.currentTimeMillis())
                .build();

        return OrderDto.fromOrderToOrderDto(orderRepository.save(order));
    }


    public OrderDto getOrderById(Long id) {
        Optional<Order> order = orderRepository.findById(id);

        if (order.isPresent()) {
            OrderDto orderDto = OrderDto.fromOrderToOrderDto(order.get());
            return orderDto;
        } else {
            throw new NoSuchElementException("Order Not Found");
        }
    }


    public List<OrderDto> findAll(){
        List<Order> orderList = orderRepository.findAll();

        return orderList.stream().map(OrderDto::fromOrderToOrderDto).toList();
    }

}
