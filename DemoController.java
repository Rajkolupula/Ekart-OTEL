package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/")
    public String home() {
        return "Ekart Application with OpenTelemetry Running";
    }

    @GetMapping("/checkout")
    public String checkout() throws InterruptedException {
        Thread.sleep(500);
        return "Checkout completed";
    }
}