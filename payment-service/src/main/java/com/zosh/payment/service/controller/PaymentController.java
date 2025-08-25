package com.zosh.payment.service.controller;

import com.razorpay.PaymentLink;
import com.stripe.exception.StripeException;
import com.zosh.payment.service.Domain.PaymentMethod;
import com.zosh.payment.service.Service.PaymentService;
import com.zosh.payment.service.Service.clients.CategoryFeignClient;
import com.zosh.payment.service.Service.clients.SaloonFeignClient;
import com.zosh.payment.service.Service.clients.ServiceOfferingFeignClient;
import com.zosh.payment.service.Service.clients.UserfeignClient;
import com.zosh.payment.service.model.PaymentOrder;
import com.zosh.payment.service.payload.dto.BookingDto;
import com.zosh.payment.service.payload.dto.Response.PaymentLinkResponse;
import com.zosh.payment.service.payload.dto.UserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;
    private final UserfeignClient userfeignClient;
    private final SaloonFeignClient saloonFeignClient;
    private final ServiceOfferingFeignClient serviceOfferingFeignClient;
    private final CategoryFeignClient categoryFeignClient;


    public PaymentController(PaymentService paymentService, UserfeignClient userfeignClient, SaloonFeignClient saloonFeignClient, ServiceOfferingFeignClient serviceOfferingFeignClient, CategoryFeignClient categoryFeignClient) {
        this.paymentService = paymentService;
        this.userfeignClient = userfeignClient;
        this.saloonFeignClient = saloonFeignClient;
        this.serviceOfferingFeignClient = serviceOfferingFeignClient;
        this.categoryFeignClient = categoryFeignClient;
    }

    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLink(
            @RequestBody BookingDto bookingDto,
            @RequestParam PaymentMethod paymentMethod,
            @RequestHeader("Authorization") String jwt
            ) throws Exception {
        System.out.println("---------------" + bookingDto);
        UserDTO user = userfeignClient.getUserProfile(jwt).getBody();
        System.out.println(user.getUserId());
        PaymentLinkResponse response = paymentService.createOrder(user,bookingDto,paymentMethod);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentOrderId(
            @PathVariable Long paymentOrderId
    ) throws Exception {
        PaymentOrder paymentOrder = paymentService.getPaymentOrderById(paymentOrderId);
        return ResponseEntity.ok(paymentOrder);
    }

    @PatchMapping("/proceed")
    public ResponseEntity<Boolean> processPaymentOrder(
            @RequestParam  String paymentId,
            @RequestParam String paymentLinkId
    ) throws Exception {
        Boolean response = false;
        PaymentOrder paymentOrder = paymentService.getPaymentOrderByPaymentId(paymentLinkId);
        if(paymentOrder!=null)
        {
             response = paymentService.proceedPayment(paymentOrder,paymentId,paymentLinkId);

        }else{
            System.out.println("PaymentOrder is null");
        }
        return ResponseEntity.ok(response);
    }

}
