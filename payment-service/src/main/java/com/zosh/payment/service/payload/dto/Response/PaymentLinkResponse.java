package com.zosh.payment.service.payload.dto.Response;

public class PaymentLinkResponse {

    private String payment_link_url;
    private String getPaymentLink_id;

    public String getGetPaymentLink_id() {
        return getPaymentLink_id;
    }

    public void setGetPaymentLink_id(String getPaymentLink_id) {
        this.getPaymentLink_id = getPaymentLink_id;
    }

    public String getPayment_link_url() {
        return payment_link_url;
    }

    public void setPayment_link_response(String payment_link_url) {
        this.payment_link_url = payment_link_url;
    }
}
