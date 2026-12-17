package services;

import common.Message;
import common.MessageQueue;
import common.models.User;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class UserService extends java.rmi.server.UnicastRemoteObject
        implements common.interfaces.IUserService, Runnable {
    private static final String SERVICE_NAME = "UserService";
    private Map<String, User> users;
    private MessageQueue messageQueue;
    private volatile boolean running;

    public UserService() throws java.rmi.RemoteException {
        super(1099);
        this.users = new ConcurrentHashMap<>();
        this.messageQueue = MessageQueue.getInstance();
        this.running = true;
        initializeSampleUsers();
    }

    private void initializeSampleUsers() {
        try {
            registerUser("Rahul Kumar", "rahul@email.com", "9876543210", "123 MG Road, Bangalore", "password123");
            registerUser("Priya Sharma", "priya@email.com", "9876543211", "456 Park Street, Mumbai", "password123");
            registerUser("Amit Patel", "amit@email.com", "9876543212", "789 Marine Drive, Delhi", "password123");
        } catch (java.rmi.RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String registerUser(String name, String email, String phone, String address, String password)
            throws java.rmi.RemoteException {
        String userId = "USER-" + System.currentTimeMillis();
        User user = new User(userId, name, email, phone, address, password);
        users.put(userId, user);
        System.out.println("✅ User registered: " + name + " (ID: " + userId + ")");
        return userId;
    }

    @Override
    public User authenticateUser(String email, String password) throws java.rmi.RemoteException {
        for (User user : users.values()) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                System.out.println("🔐 User authenticated: " + user.getName());
                return user;
            }
        }
        System.out.println("❌ Authentication failed for: " + email);
        return null;
    }

    @Override
    public User getUserById(String userId) throws java.rmi.RemoteException {
        return users.get(userId);
    }

    @Override
    public boolean updateWalletBalance(String userId, double amount) throws java.rmi.RemoteException {
        User user = users.get(userId);
        if (user != null) {
            user.setWalletBalance(user.getWalletBalance() + amount);
            System.out.println("💰 Wallet updated for " + user.getName() + ": ₹" + user.getWalletBalance());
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
            case "GET_USER":
                try {
                    String userId = (String) message.getData("userId");
                    User user = getUserById(userId);

                    Message response = new Message("USER_DATA", SERVICE_NAME, message.getSender());
                    response.addData("user", user);
                    messageQueue.publish(response);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }
                break;

            case "UPDATE_WALLET":
                String uid = (String) message.getData("userId");
                double amount = (Double) message.getData("amount");
                boolean success = false;
                try {
                    success = updateWalletBalance(uid, amount);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }

                Message walletResponse = new Message("WALLET_UPDATED", SERVICE_NAME, message.getSender());
                walletResponse.addData("success", success);
                messageQueue.publish(walletResponse);
                break;
        }
    }

    public void stop() {
        running = false;
    }

    @Override
    public Map<String, User> getAllUsers() throws java.rmi.RemoteException {
        return new ConcurrentHashMap<>(users);
    }
}
