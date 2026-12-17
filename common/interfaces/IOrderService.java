package common.interfaces;

import common.models.Order;
import common.models.OrderItem;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface IOrderService extends Remote {
    String createOrder(String userId, String restaurantId, String deliveryAddress, List<OrderItem> items)
            throws RemoteException;

    Order getOrderById(String orderId) throws RemoteException;

    List<Order> getOrdersByUser(String userId) throws RemoteException;

    List<Order> getOrdersByRestaurant(String restaurantId) throws RemoteException;

    boolean updateOrderStatus(String orderId, Order.OrderStatus newStatus) throws RemoteException;

    void assignDeliveryPerson(String orderId, String deliveryPersonId) throws RemoteException;

    void setPaymentId(String orderId, String paymentId) throws RemoteException;

    java.util.Map<String, common.models.Order> getAllOrders() throws RemoteException;
}
