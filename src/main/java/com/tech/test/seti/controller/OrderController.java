package com.tech.test.seti.controller;

import com.tech.test.seti.dto.request.SendOrderRequest;
import com.tech.test.seti.dto.response.SendOrderResponse;
import com.tech.test.seti.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/enviar-pedido")
    public ResponseEntity<SendOrderResponse> sendOrder(@RequestBody SendOrderRequest request) {
        SendOrderResponse response = orderService.processOrder(request);
        return ResponseEntity.ok(response);
    }
}