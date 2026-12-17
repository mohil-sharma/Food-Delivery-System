package services;

import common.Message;
import common.MessageQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;

public class NotificationService extends java.rmi.server.UnicastRemoteObject
        implements common.interfaces.INotificationService, Runnable {
    private static final String SERVICE_NAME = "NotificationService";
    private Map<String, List<common.models.Notification>> userNotifications;
    private MessageQueue messageQueue;
    private volatile boolean running;

    public NotificationService() throws java.rmi.RemoteException {
        super(1099);
        this.userNotifications = new ConcurrentHashMap<>();
        this.messageQueue = MessageQueue.getInstance();
        this.running = true;
    }

    @Override
    public void sendNotification(String userId, String message) throws java.rmi.RemoteException {
        common.models.Notification notification = new common.models.Notification(message, new Date());

        userNotifications.putIfAbsent(userId, new ArrayList<>());
        userNotifications.get(userId).add(notification);

        System.out.println("🔔 Notification sent to user " + userId + ": " + message);
    }

    @Override
    public List<common.models.Notification> getNotifications(String userId) throws java.rmi.RemoteException {
        return userNotifications.getOrDefault(userId, new ArrayList<>());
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
            case "SEND_NOTIFICATION":
                String userId = (String) message.getData("userId");
                String notificationMessage = (String) message.getData("message");
                try {
                    sendNotification(userId, notificationMessage);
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
