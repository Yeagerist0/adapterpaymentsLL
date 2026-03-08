package com.example.payments;

import java.util.HashMap;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        Map<String, PaymentGateway> registry = new HashMap<>();
        registry.put("fastpay", new FastPayAdapter(new FastPayClient()));
        registry.put("safecash", new SafeCashAdapter(new SafeCashClient()));

        for (Map.Entry<String, PaymentGateway> entry : registry.entrySet()) {
            OrderService service = new OrderService(entry.getValue());
            String txnId = service.placeOrder("cust-001", 5000);
            System.out.println("[" + entry.getKey() + "] txnId = " + txnId);
        }
    }
}
