package com.zosh.payment.service.Service;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import com.zosh.payment.service.Domain.PaymentMethod;
import com.zosh.payment.service.model.PaymentOrder;
import com.zosh.payment.service.payload.dto.BookingDto;
import com.zosh.payment.service.payload.dto.Response.PaymentLinkResponse;
import com.zosh.payment.service.payload.dto.UserDTO;

public interface PaymentService {
    PaymentLinkResponse createOrder(UserDTO user, BookingDto bookingDto, PaymentMethod paymentMethod) throws Exception;
    PaymentOrder getPaymentOrderById(Long id) throws Exception;
    PaymentOrder getPaymentOrderByPaymentId(String paymentId);
    PaymentLink createRazorpayPaymentLink(UserDTO userDTO,
                                          Long amount,
                                          Long oderid) throws Exception;

    String createStripePaymentLink(UserDTO userDTO,
                                   Long amount,
                                   Long oderid) throws StripeException;

    Boolean proceedPayment(PaymentOrder paymentOrder,String paymentId,String paymentLinkId) throws RazorpayException;


}
