package com.spring_cloud.eureka.client.order;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ProductClient productClient;

    public String getProductInfo() {
        return productClient.getProduct();
    }

    public String getOrder(String orderId) {
        if (orderId.equals("1")) {
            String productInfo = getProductInfo();
            return "Your order is " + orderId + " and " + productInfo;
        }
        return "Not exist order...";
    }
}
