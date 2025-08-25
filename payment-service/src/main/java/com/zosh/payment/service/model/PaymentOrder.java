package com.zosh.payment.service.model;

import com.zosh.payment.service.Domain.PaymentMethod;
import com.zosh.payment.service.Domain.PaymentOrderStatus;
import jakarta.persistence.*;

@Entity
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long ID;
    @Column(nullable = false)
    private Long AMOUNT;
    @Column(nullable = false)
    private PaymentOrderStatus STATUS = PaymentOrderStatus.PENDING;
    @Column(nullable = false)
    private PaymentMethod PAYMENT_METHOD;
    private String paymentLinkId;
    @Column(nullable = false)
    private Long userId;
    @Column(nullable = false)
    private Long bookingId;
    @Column(nullable = false)
    private Long saloonId;

    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public Long getAMOUNT() {
        return AMOUNT;
    }

    public void setAMOUNT(Long AMOUNT) {
        this.AMOUNT = AMOUNT;
    }

    public PaymentOrderStatus getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(PaymentOrderStatus STATUS) {
        this.STATUS = STATUS;
    }

    public PaymentMethod getPAYMENT_METHOD() {
        return PAYMENT_METHOD;
    }

    public void setPAYMENT_METHOD(PaymentMethod PAYMENT_METHOD) {
        this.PAYMENT_METHOD = PAYMENT_METHOD;
    }

    public String getPaymentLinkId() {
        return paymentLinkId;
    }

    public void setPaymentLinkId(String PAYMENT_LINK_ID) {
        this.paymentLinkId = PAYMENT_LINK_ID;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getSaloonId() {
        return saloonId;
    }

    public void setSaloonId(Long saloonId) {
        this.saloonId = saloonId;
    }

    @Override
    public String toString() {
        return "PaymentOrder{" +
                "ID=" + ID +
                ", AMOUNT=" + AMOUNT +
                ", STATUS=" + STATUS +
                ", PAYMENT_METHOD=" + PAYMENT_METHOD +
                ", PAYMENT_LINK_ID='" + paymentLinkId + '\'' +
                ", userId=" + userId +
                ", bookingId=" + bookingId +
                ", saloonId=" + saloonId +
                '}';
    }
}
