package services;

import common.Message;
import common.MessageQueue;
import common.models.Order;
import common.models.OrderItem;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class OrderService extends java.rmi.server.UnicastRemoteObject
        implements common.interfaces.IOrderService, Runnable {
    private static final String SERVICE_NAME = "OrderService";
    private Map<String, Order> orders;
    private MessageQueue messageQueue;
    private volatile boolean running;

    public OrderService() throws java.rmi.RemoteException {
        super(1099);
        this.orders = new ConcurrentHashMap<>();
        this.messageQueue = MessageQueue.getInstance();
        this.running = true;
    }

    @Override
    public String createOrder(String userId, String restaurantId, String deliveryAddress, List<OrderItem> items)
            throws java.rmi.RemoteException {
        String orderId = "ORD-" + System.currentTimeMillis();
        Order order = new Order(orderId, userId, restaurantId, deliveryAddress);

        for (OrderItem item : items) {
            order.addItem(item);
        }

        orders.put(orderId, order);
        System.out.println("📦 Order created: " + orderId + " for user " + userId);

        // Notify other services
        Message paymentMsg = new Message("PROCESS_PAYMENT", SERVICE_NAME, "PaymentService");
        paymentMsg.addData("orderId", orderId);
        paymentMsg.addData("userId", userId);
        paymentMsg.addData("amount", order.getTotalAmount());
        messageQueue.publish(paymentMsg);

        return orderId;
    }

    @Override
    public Order getOrderById(String orderId) throws java.rmi.RemoteException {
        return orders.get(orderId);
    }

    @Override
    public List<Order> getOrdersByUser(String userId) throws java.rmi.RemoteException {
        return orders.values().stream()
                .filter(order -> order.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> getOrdersByRestaurant(String restaurantId) throws java.rmi.RemoteException {
        return orders.values().stream()
                .filter(order -> order.getRestaurantId().equals(restaurantId))
                .collect(Collectors.toList());
    }

    @Override
    public boolean updateOrderStatus(String orderId, Order.OrderStatus newStatus) throws java.rmi.RemoteException {
        Order order = orders.get(orderId);
        if (order != null) {
            order.setStatus(newStatus);
            System.out.println("🔄 Order " + orderId + " status updated to: " + newStatus);

            // Notify notification service
            Message notificationMsg = new Message("SEND_NOTIFICATION", SERVICE_NAME, "NotificationService");
            notificationMsg.addData("userId", order.getUserId());
            notificationMsg.addData("message", "Your order #" + orderId + " is " + newStatus);
            messageQueue.publish(notificationMsg);

            // If confirmed, assign delivery person
            if (newStatus == Order.OrderStatus.CONFIRMED) {
                Message deliveryMsg = new Message("ASSIGN_DELIVERY", SERVICE_NAME, "DeliveryService");
                deliveryMsg.addData("orderId", orderId);
                deliveryMsg.addData("restaurantId", order.getRestaurantId());
                deliveryMsg.addData("deliveryAddress", order.getDeliveryAddress());
                messageQueue.publish(deliveryMsg);
            }

            return true;
        }
        return false;
    }

    @Override
    public void assignDeliveryPerson(String orderId, String deliveryPersonId) throws java.rmi.RemoteException {
        Order order = orders.get(orderId);
        if (order != null) {
            order.setDeliveryPersonId(deliveryPersonId);
            System.out.println("🚴 Delivery person " + deliveryPersonId + " assigned to order " + orderId);
        }
    }

    @Override
    public void setPaymentId(String orderId, String paymentId) throws java.rmi.RemoteException {
        Order order = orders.get(orderId);
        if (order != null) {
            order.setPaymentId(paymentId);
        }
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
            case "PAYMENT_SUCCESS":
                String orderId = (String) message.getData("orderId");
                String paymentId = (String) message.getData("paymentId");
                try {
                    setPaymentId(orderId, paymentId);
                    updateOrderStatus(orderId, Order.OrderStatus.CONFIRMED);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }
                break;

            case "PAYMENT_FAILED":
                String failedOrderId = (String) message.getData("orderId");
                try {
                    updateOrderStatus(failedOrderId, Order.OrderStatus.CANCELLED);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }
                break;

            case "DELIVERY_ASSIGNED":
                String deliveryOrderId = (String) message.getData("orderId");
                String deliveryPersonId = (String) message.getData("deliveryPersonId");
                try {
                    assignDeliveryPerson(deliveryOrderId, deliveryPersonId);
                    updateOrderStatus(deliveryOrderId, Order.OrderStatus.PREPARING);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }
                break;

            case "ORDER_PICKED_UP":
                String pickedOrderId = (String) message.getData("orderId");
                try {
                    updateOrderStatus(pickedOrderId, Order.OrderStatus.PICKED_UP);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }
                break;

            case "ORDER_DELIVERED":
                String deliveredOrderId = (String) message.getData("orderId");
                try {
                    updateOrderStatus(deliveredOrderId, Order.OrderStatus.DELIVERED);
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
    public Map<String, Order> getAllOrders() throws java.rmi.RemoteException {
        return new ConcurrentHashMap<>(orders);
    }
}
