package com.azeez.ecommerce.client.payment;

import com.azeez.ecommerce.common.template.ResponseBody;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "payment-service",
        url = "${application.config.payment-url}"
)
public interface PaymentClient {
    @PostMapping
    ResponseBody<Long> requestOrderPayment(
            @RequestBody PaymentRequest paymentRequest
    );
}
