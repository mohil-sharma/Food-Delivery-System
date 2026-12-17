package common.models;

import java.io.Serializable;
import java.util.Date;

public class Payment implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum PaymentMethod {
        WALLET, CREDIT_CARD, DEBIT_CARD, UPI, CASH
    }
    
    public enum PaymentStatus {
        PENDING, SUCCESS, FAILED, REFUNDED
    }
    
    private String paymentId;
    private String orderId;
    private String userId;
    private double amount;
    private PaymentMethod method;
    private PaymentStatus status;
    private Date paymentTime;
    private String transactionId;
    
    public Payment(String paymentId, String orderId, String userId, double amount, PaymentMethod method) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.userId = userId;
        this.amount = amount;
        this.method = method;
        this.status = PaymentStatus.PENDING;
        this.paymentTime = new Date();
        this.transactionId = "TXN-" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }
    
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    
    public Date getPaymentTime() { return paymentTime; }
    public void setPaymentTime(Date paymentTime) { this.paymentTime = paymentTime; }
    
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    
    @Override
    public String toString() {
        return "Payment #" + paymentId + " - ₹" + amount + " (" + status + ")";
    }
}
