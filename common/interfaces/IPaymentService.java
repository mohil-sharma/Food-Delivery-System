package common.interfaces;

import common.models.Payment;
import common.models.Payment.PaymentMethod;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface IPaymentService extends Remote {
    String processPayment(String orderId, String userId, double amount, PaymentMethod method) throws RemoteException;

    Payment getPaymentById(String paymentId) throws RemoteException;

    Payment getPaymentByOrderId(String orderId) throws RemoteException;

    boolean refundPayment(String paymentId) throws RemoteException;

    java.util.Map<String, common.models.Payment> getAllPayments() throws RemoteException;
}
