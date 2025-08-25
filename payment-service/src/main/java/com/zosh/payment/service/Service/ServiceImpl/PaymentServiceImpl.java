package com.zosh.payment.service.Service.ServiceImpl;

import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import com.zosh.payment.service.Domain.PaymentMethod;
import com.zosh.payment.service.Domain.PaymentOrderStatus;
import com.zosh.payment.service.Service.PaymentService;
import com.zosh.payment.service.messaging.BookingEventProducer;
import com.zosh.payment.service.messaging.NotificationEventProducer;
import com.zosh.payment.service.model.PaymentOrder;
import com.zosh.payment.service.payload.dto.BookingDto;
import com.zosh.payment.service.payload.dto.Response.PaymentLinkResponse;
import com.zosh.payment.service.payload.dto.UserDTO;
import com.zosh.payment.service.repository.PaymentRepository;
import org.json.JSONObject;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingEventProducer bookingEventProducer;
    private final NotificationEventProducer notificationEventProducer;

    @Value("${stripe.api.key}")
private String stripeApiKey;
    @Value("${razorpay.api.key}")
    private String razorpayApiKey;

    @Value("${razorpay.api.secret}")
    private String razorpayApiSecret;



    //need api-key, clientSecret-Razorpay
    //need api-key, clientSecret-stripe



    public PaymentServiceImpl(PaymentRepository paymentRepository, RabbitTemplate rabbitTemplate, BookingEventProducer bookingEventProducer, NotificationEventProducer notificationEventProducer) {
        this.paymentRepository = paymentRepository;

        this.bookingEventProducer = bookingEventProducer;
        this.notificationEventProducer = notificationEventProducer;
    }

    @Override
    public PaymentLinkResponse createOrder(UserDTO user, BookingDto bookingDto, PaymentMethod paymentMethod) throws Exception {
       Long amount = (long) bookingDto.getTotalPrice();

        PaymentOrder order = new PaymentOrder();
        order.setUserId(user.getUserId());
        order.setAMOUNT(amount);
        order.setBookingId(bookingDto.getId());
        order.setSaloonId(bookingDto.getSaloonId());
        order.setPAYMENT_METHOD(paymentMethod);

        PaymentOrder paymentOrder = paymentRepository.save(order);

        PaymentLinkResponse response = new PaymentLinkResponse();
        if(paymentMethod.equals(PaymentMethod.RAZORPAY))
        {
            PaymentLink paymentLink = createRazorpayPaymentLink(user,
                    paymentOrder.getAMOUNT(),
                    paymentOrder.getID());

            String paymentUrl = paymentLink.get("short_url");
            String paymentUrlId = paymentLink.get("id");
            response.setPayment_link_response(paymentUrlId);
            response.setGetPaymentLink_id(paymentUrlId);

            order.setPaymentLinkId(paymentUrlId);
            paymentRepository.save(order);
        }else{
            String paymentURL = createStripePaymentLink(user,
                    order.getAMOUNT(),
                    order.getID());
            response.setPayment_link_response(paymentURL);

        }
        return response;
    }

    @Override
    public PaymentOrder getPaymentOrderById(Long id) throws Exception {
        PaymentOrder paymentOrder = paymentRepository.findById(id).orElseThrow();
        if(paymentOrder==null)
        {
            throw new Exception("payment order not found");
        }
        return paymentOrder;
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentId(String paymentId) {
        return paymentRepository.findByPaymentLinkId(paymentId);
    }

    @Override
    public PaymentLink createRazorpayPaymentLink(UserDTO user,
                                                 Long Amount,
                                                 Long orderId
    )
            throws Exception {

        Long amount = Amount * 100;


        try {
            // Instantiate a Razorpay client with your key ID and secret
            RazorpayClient razorpay = new RazorpayClient(razorpayApiKey, razorpayApiSecret);

            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount",amount);
            paymentLinkRequest.put("currency","INR");

            // Create a JSON object with the customer details
            JSONObject customer = new JSONObject();
            customer.put("name",user.getUserFullName());
            customer.put("email",user.getUserEmail());
            paymentLinkRequest.put("customer",customer);

            // Create a JSON object with the notification settings
            JSONObject notify = new JSONObject();
            notify.put("email",true);
            notify.put("sms",true);
            paymentLinkRequest.put("notify",notify);

            // Set the reminder settings
            paymentLinkRequest.put("reminder_enable",true);

            // Set the callback URL and method
            paymentLinkRequest.put("callback_url","http://localhost:3000/payment-success/"+orderId);
            paymentLinkRequest.put("callback_method","get");

            PaymentLink payment = razorpay.paymentLink.create(paymentLinkRequest);

            return payment;

        } catch (RazorpayException e) {

            System.out.println("Error creating payment link: " + e.getMessage());
            throw new RazorpayException(e.getMessage());
        }
    }



    @Override
    public String createStripePaymentLink(UserDTO userDTO, Long amount, Long oderid) throws StripeException {

        Stripe.apiKey=stripeApiKey;
        SessionCreateParams params = SessionCreateParams.builder().addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:3000/payment-success/"+oderid)
                .setCancelUrl("http://localhost:3000/payment-cancel")
                .addLineItem(SessionCreateParams.LineItem.builder()
                        .setQuantity(1L)
                        .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
                        .setCurrency("USD")
                        .setUnitAmount(amount*1000)
                        .setProductData(
                                SessionCreateParams.LineItem
                                .PriceData
                                .ProductData.
                                builder()
                                        .setName("Saloon appointement booking-succcess")
                                        .build()).build())
                        .build()).build();
        Session session =  Session.create(params);

        return session.getUrl();
    }

    @Override
    public Boolean proceedPayment(PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws RazorpayException {
        if(paymentOrder.getSTATUS().equals(PaymentOrderStatus.PENDING)){
            if(paymentOrder.getPAYMENT_METHOD().equals(PaymentMethod.RAZORPAY))
            {
                RazorpayClient razorpayClient = new RazorpayClient(razorpayApiKey,razorpayApiSecret);
                Payment payment = razorpayClient.payments.fetch(paymentId);
                Integer amount = payment.get("amount");
                String status = payment.get("status");

                if(status.equals("captured"))
                {
                    bookingEventProducer.sentBookingUpdateEventOrder(paymentOrder);
                    notificationEventProducer.sendNotification(paymentOrder.getBookingId(),
                            paymentOrder.getUserId(),
                            paymentOrder.getSaloonId());

                    paymentOrder.setSTATUS(PaymentOrderStatus.SUCCESS);
                    paymentRepository.save(paymentOrder);
                    return true;
                }
                return false;
            }else{

                paymentOrder.setSTATUS(PaymentOrderStatus.SUCCESS);
                paymentRepository.save(paymentOrder);
                return true;

            }
        }
        return false;
    }
}
