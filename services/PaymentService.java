package services;

import common.Message;
import common.MessageQueue;
import common.models.Payment;
import common.models.Payment.PaymentMethod;
import common.models.Payment.PaymentStatus;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class PaymentService extends java.rmi.server.UnicastRemoteObject
        implements common.interfaces.IPaymentService, Runnable {
    private static final String SERVICE_NAME = "PaymentService";
    private Map<String, Payment> payments;
    private MessageQueue messageQueue;
    private volatile boolean running;

    public PaymentService() throws java.rmi.RemoteException {
        super(1099);
        this.payments = new ConcurrentHashMap<>();
        this.messageQueue = MessageQueue.getInstance();
        this.running = true;
    }

    @Override
    public String processPayment(String orderId, String userId, double amount, PaymentMethod method)
            throws java.rmi.RemoteException {
        String paymentId = "PAY-" + System.currentTimeMillis();
        Payment payment = new Payment(paymentId, orderId, userId, amount, method);

        // Simulate payment processing
        boolean success = simulatePaymentProcessing(method, amount);

        if (success) {
            payment.setStatus(PaymentStatus.SUCCESS);
            payments.put(paymentId, payment);
            System.out.println("💳 Payment successful: " + paymentId + " - ₹" + amount);

            // Notify order service
            Message orderMsg = new Message("PAYMENT_SUCCESS", SERVICE_NAME, "OrderService");
            orderMsg.addData("orderId", orderId);
            orderMsg.addData("paymentId", paymentId);
            messageQueue.publish(orderMsg);

            // Update user wallet if wallet payment
            if (method == PaymentMethod.WALLET) {
                Message walletMsg = new Message("UPDATE_WALLET", SERVICE_NAME, "UserService");
                walletMsg.addData("userId", userId);
                walletMsg.addData("amount", -amount);
                messageQueue.publish(walletMsg);
            }

        } else {
            payment.setStatus(PaymentStatus.FAILED);
            payments.put(paymentId, payment);
            System.out.println("❌ Payment failed: " + paymentId);

            // Notify order service
            Message orderMsg = new Message("PAYMENT_FAILED", SERVICE_NAME, "OrderService");
            orderMsg.addData("orderId", orderId);
            messageQueue.publish(orderMsg);
        }

        return paymentId;
    }

    private boolean simulatePaymentProcessing(PaymentMethod method, double amount) {
        try {
            // Simulate processing delay
            Thread.sleep(500);

            // 95% success rate for simulation
            return Math.random() < 0.95;
        } catch (InterruptedException e) {
            return false;
        }
    }

    @Override
    public Payment getPaymentById(String paymentId) throws java.rmi.RemoteException {
        return payments.get(paymentId);
    }

    @Override
    public Payment getPaymentByOrderId(String orderId) throws java.rmi.RemoteException {
        for (Payment payment : payments.values()) {
            if (payment.getOrderId().equals(orderId)) {
                return payment;
            }
        }
        return null;
    }

    @Override
    public boolean refundPayment(String paymentId) throws java.rmi.RemoteException {
        Payment payment = payments.get(paymentId);
        if (payment != null && payment.getStatus() == PaymentStatus.SUCCESS) {
            payment.setStatus(PaymentStatus.REFUNDED);
            System.out.println("💸 Payment refunded: " + paymentId);

            // Update user wallet
            Message walletMsg = new Message("UPDATE_WALLET", SERVICE_NAME, "UserService");
            walletMsg.addData("userId", payment.getUserId());
            walletMsg.addData("amount", payment.getAmount());
            messageQueue.publish(walletMsg);

            return true;
        }
        return false;
    }

    @Override
    public void run() {
        System.out.println("🚀 " + SERVICE_NAME + " started...");

        while (running) {
            try {
                Message message = messageQueue.consume(SERVICE_NAME);

                if (message != null) {
                    processMessage(message);
                }

                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("🛑 " + SERVICE_NAME + " stopped.");
    }

    private void processMessage(Message message) {
        switch (message.getType()) {
            case "PROCESS_PAYMENT":
                String orderId = (String) message.getData("orderId");
                String userId = (String) message.getData("userId");
                double amount = (Double) message.getData("amount");

                // Default to WALLET for simulation
                try {
                    processPayment(orderId, userId, amount, PaymentMethod.WALLET);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }
                break;
        }
    }

    public void stop() {
        running = false;
    }

    @Override
    public Map<String, Payment> getAllPayments() throws java.rmi.RemoteException {
        return new ConcurrentHashMap<>(payments);
    }
}
