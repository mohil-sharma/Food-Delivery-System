package services;

import common.Message;
import common.MessageQueue;
import common.models.Restaurant;
import common.models.MenuItem;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class RestaurantService extends java.rmi.server.UnicastRemoteObject
        implements common.interfaces.IRestaurantService, Runnable {
    private static final String SERVICE_NAME = "RestaurantService";
    private Map<String, Restaurant> restaurants;
    private MessageQueue messageQueue;
    private volatile boolean running;

    public RestaurantService() throws java.rmi.RemoteException {
        super(1099);
        this.restaurants = new ConcurrentHashMap<>();
        this.messageQueue = MessageQueue.getInstance();
        this.running = true;
        initializeSampleRestaurants();
    }

    private void initializeSampleRestaurants() {
        // Restaurant 1: Indian Cuisine
        Restaurant r1 = new Restaurant("REST-001", "Spice Garden", "Indian", "12 MG Road, Bangalore", 4.5);
        r1.addMenuItem(new MenuItem("ITEM-001", "Butter Chicken", "Creamy chicken curry", 280.0, "Main Course", false));
        r1.addMenuItem(new MenuItem("ITEM-002", "Paneer Tikka", "Grilled cottage cheese", 220.0, "Starter", true));
        r1.addMenuItem(new MenuItem("ITEM-003", "Dal Makhani", "Black lentil curry", 180.0, "Main Course", true));
        r1.addMenuItem(new MenuItem("ITEM-004", "Naan", "Indian flatbread", 40.0, "Bread", true));
        restaurants.put(r1.getRestaurantId(), r1);

        // Restaurant 2: Chinese Cuisine
        Restaurant r2 = new Restaurant("REST-002", "Dragon Wok", "Chinese", "45 Brigade Road, Bangalore", 4.3);
        r2.addMenuItem(new MenuItem("ITEM-005", "Hakka Noodles", "Stir-fried noodles", 160.0, "Main Course", true));
        r2.addMenuItem(new MenuItem("ITEM-006", "Manchurian", "Deep-fried veggie balls", 180.0, "Starter", true));
        r2.addMenuItem(new MenuItem("ITEM-007", "Fried Rice", "Wok-tossed rice", 150.0, "Main Course", true));
        r2.addMenuItem(new MenuItem("ITEM-008", "Spring Rolls", "Crispy rolls", 120.0, "Starter", true));
        restaurants.put(r2.getRestaurantId(), r2);

        // Restaurant 3: Pizza
        Restaurant r3 = new Restaurant("REST-003", "Pizza Palace", "Italian", "78 Indiranagar, Bangalore", 4.7);
        r3.addMenuItem(new MenuItem("ITEM-009", "Margherita Pizza", "Classic pizza", 250.0, "Pizza", true));
        r3.addMenuItem(new MenuItem("ITEM-010", "Pepperoni Pizza", "Spicy pepperoni", 320.0, "Pizza", false));
        r3.addMenuItem(new MenuItem("ITEM-011", "Garlic Bread", "Toasted bread", 100.0, "Starter", true));
        r3.addMenuItem(new MenuItem("ITEM-012", "Pasta Alfredo", "Creamy pasta", 240.0, "Pasta", true));
        restaurants.put(r3.getRestaurantId(), r3);

        // Restaurant 4: South Indian
        Restaurant r4 = new Restaurant("REST-004", "Dosa Corner", "South Indian", "23 Koramangala, Bangalore", 4.4);
        r4.addMenuItem(new MenuItem("ITEM-013", "Masala Dosa", "Crispy dosa with potato", 80.0, "Main Course", true));
        r4.addMenuItem(new MenuItem("ITEM-014", "Idli Sambar", "Steamed rice cakes", 60.0, "Breakfast", true));
        r4.addMenuItem(new MenuItem("ITEM-015", "Vada", "Fried lentil donuts", 50.0, "Snack", true));
        r4.addMenuItem(new MenuItem("ITEM-016", "Filter Coffee", "South Indian coffee", 30.0, "Beverage", true));
        restaurants.put(r4.getRestaurantId(), r4);

        System.out.println("✅ Initialized " + restaurants.size() + " restaurants");
    }

    @Override
    public List<Restaurant> getAllRestaurants() throws java.rmi.RemoteException {
        return new ArrayList<>(restaurants.values());
    }

    @Override
    public Restaurant getRestaurantById(String restaurantId) throws java.rmi.RemoteException {
        return restaurants.get(restaurantId);
    }

    @Override
    public List<Restaurant> searchRestaurants(String query) throws java.rmi.RemoteException {
        List<Restaurant> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();

        for (Restaurant restaurant : restaurants.values()) {
            if (restaurant.getName().toLowerCase().contains(lowerQuery) ||
                    restaurant.getCuisine().toLowerCase().contains(lowerQuery)) {
                results.add(restaurant);
            }
        }

        return results;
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
            case "GET_RESTAURANTS":
                List<Restaurant> allRestaurants = null;
                try {
                    allRestaurants = getAllRestaurants();
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                    allRestaurants = new ArrayList<>();
                }

                Message response = new Message("RESTAURANT_LIST", SERVICE_NAME, message.getSender());
                response.addData("restaurants", allRestaurants);
                messageQueue.publish(response);
                break;

            case "GET_RESTAURANT":
                String restaurantId = (String) message.getData("restaurantId");
                Restaurant restaurant = null;
                try {
                    restaurant = getRestaurantById(restaurantId);
                } catch (java.rmi.RemoteException e) {
                    e.printStackTrace();
                }

                Message restaurantResponse = new Message("RESTAURANT_DATA", SERVICE_NAME, message.getSender());
                restaurantResponse.addData("restaurant", restaurant);
                messageQueue.publish(restaurantResponse);
                break;
        }
    }

    public void stop() {
        running = false;
    }
}
