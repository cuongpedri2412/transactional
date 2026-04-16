package com.example.shop_project.controller;

import com.example.shop_project.dto.OrderDTO;
import com.example.shop_project.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {
    private final OrderService service;
    @GetMapping("/n1")
    public List<OrderDTO> n1(){
        return service.getN1();
    }
    @GetMapping("/dto")
    public List<OrderDTO> dto(){
        return service.getDTO();
    }
    @PostMapping("/create")
    public String create(@RequestParam Long customerId,
                         @RequestParam Long productId,
                         @RequestParam int quantity) {

        service.createOrder(customerId, productId, quantity);
        return "OK";
    }
}
