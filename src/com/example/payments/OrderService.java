package com.example.payments;

import java.util.Objects;

public class OrderService {
    private final PaymentGateway gateway;

    public OrderService(PaymentGateway gateway) {
        this.gateway = Objects.requireNonNull(gateway);
    }

    public String placeOrder(String customerId, int amountCents) {
        Objects.requireNonNull(customerId);
        return gateway.charge(customerId, amountCents);
    }
}
