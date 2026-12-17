package services;

import common.Message;
import common.MessageQueue;
import common.models.DeliveryPerson;
import common.models.DeliveryPerson.DeliveryStatus;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class DeliveryService extends java.rmi.server.UnicastRemoteObject
        implements common.interfaces.IDeliveryService, Runnable {
    private static final String SERVICE_NAME = "DeliveryService";
    private Map<String, DeliveryPerson> deliveryPersons;
    private MessageQueue messageQueue;
    private volatile boolean running;

    public DeliveryService() throws java.rmi.RemoteException {
        super(1099);
        this.deliveryPersons = new ConcurrentHashMap<>();
        this.messageQueue = MessageQueue.getInstance();
        this.running = true;
        initializeSampleDeliveryPersons();
    }

    private void initializeSampleDeliveryPersons() {
        try {
            addDeliveryPerson("Ravi Kumar", "9123456780", "KA01AB1234");
            addDeliveryPerson("Suresh Reddy", "9123456781", "KA01CD5678");
            addDeliveryPerson("Vijay Singh", "9123456782", "KA01EF9012");
            addDeliveryPerson("Anil Verma", "9123456783", "KA01GH3456");
            addDeliveryPerson("Kiran Rao", "9123456784", "KA01IJ7890");
        } catch (java.rmi.RemoteException e) {
            e.printStackTrace();
        }
        System.out.println("✅ Initialized " + deliveryPersons.size() + " delivery persons");
    }

    @Override
    public String addDeliveryPerson(String name, String phone, String vehicleNumber) throws java.rmi.RemoteException {
        String id = "DEL-" + System.currentTimeMillis() + "-" + (int) (Math.random() * 1000);
        DeliveryPerson person = new DeliveryPerson(id, name, phone, vehicleNumber);
        deliveryPersons.put(id, person);
        return id;
    }

    @Override
    public DeliveryPerson getAvailableDeliveryPerson() throws java.rmi.RemoteException {
        for (DeliveryPerson person : deliveryPersons.values()) {
            if (person.getStatus() == DeliveryStatus.AVAILABLE) {
                return person;
            }
        }
        return null;
    }

    @Override
    public boolean assignDelivery(String orderId, String restaurantId, String deliveryAddress)
            throws java.rmi.RemoteException {
        DeliveryPerson person = getAvailableDeliveryPerson();

        if (person != null) {
            person.setStatus(DeliveryStatus.BUSY);
            person.setCurrentOrderId(orderId);
            System.out.println("🚴 " + person.getName() + " assigned to order " + orderId);

            // Notify order service
            Message orderMsg = new Message("DELIVERY_ASSIGNED", SERVICE_NAME, "OrderService");
            orderMsg.addData("orderId", orderId);
            orderMsg.addData("deliveryPersonId", person.getDeliveryPersonId());
            messageQueue.publish(orderMsg);

            // Simulate delivery in background
            new Thread(() -> simulateDelivery(orderId, person)).start();

            return true;
        } else {
            System.out.println("⚠️ No delivery person available for order " + orderId);
            return false;
        }
    }

    private void simulateDelivery(String orderId, DeliveryPerson person) {
        try {
            // Simulate restaurant pickup (5 seconds)
            Thread.sleep(5000);

            Message pickupMsg = new Message("ORDER_PICKED_UP", SERVICE_NAME, "OrderService");
            pickupMsg.addData("orderId", orderId);
            messageQueue.publish(pickupMsg);

            // Simulate delivery time (10 seconds)
            Thread.sleep(10000);

            // Mark as delivered
            Message deliveredMsg = new Message("ORDER_DELIVERED", SERVICE_NAME, "OrderService");
            deliveredMsg.addData("orderId", orderId);
            messageQueue.publish(deliveredMsg);

            // Make delivery person available again
            person.setStatus(DeliveryStatus.AVAILABLE);
            person.setCurrentOrderId(null);
            System.out.println("✅ Order " + orderId + " delivered by " + person.getName());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public DeliveryPerson getDeliveryPersonById(String deliveryPersonId) throws java.rmi.RemoteException {
        return deliveryPersons.get(deliveryPersonId);
    }

    @Override
    public List<DeliveryPerson> getAllDeliveryPersons() throws java.rmi.RemoteException {
        return new ArrayList<>(deliveryPersons.values());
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
            case "ASSIGN_DELIVERY":
                String orderId = (String) message.getData("orderId");
                String restaurantId = (String) message.getData("restaurantId");
                String deliveryAddress = (String) message.getData("deliveryAddress");
                try {
                    assignDelivery(orderId, restaurantId, deliveryAddress);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }
                break;
        }
    }

    public void stop() {
        running = false;
    }
}
