import services.*;
import common.interfaces.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class FoodDeliveryServer {
    public static void main(String[] args) {
        try {
            System.out.println("Starting Food Delivery Server...");

            // Create services
            IUserService userService = new UserService();
            IRestaurantService restaurantService = new RestaurantService();
            IOrderService orderService = new OrderService();
            IPaymentService paymentService = new PaymentService();
            IDeliveryService deliveryService = new DeliveryService();
            INotificationService notificationService = new NotificationService();

            // specific services also implement Runnable, so we can start their threads if
            // needed
            // However, RMI handles threading for requests.
            // But if they have background tasks (like NotificationService processing
            // queue), they need to be started.
            // Let's check which services are Runnable.
            // All of them are Runnable in the original design to process the MessageQueue.
            // We should still start them to process messages.

            new Thread((Runnable) userService, "UserService").start();
            new Thread((Runnable) restaurantService, "RestaurantService").start();
            new Thread((Runnable) orderService, "OrderService").start();
            new Thread((Runnable) paymentService, "PaymentService").start();
            new Thread((Runnable) deliveryService, "DeliveryService").start();
            new Thread((Runnable) notificationService, "NotificationService").start();

            // Create Registry
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind services
            registry.rebind("UserService", userService);
            registry.rebind("RestaurantService", restaurantService);
            registry.rebind("OrderService", orderService);
            registry.rebind("PaymentService", paymentService);
            registry.rebind("DeliveryService", deliveryService);
            registry.rebind("NotificationService", notificationService);

            System.out.println("✅ Server ready on port 1099");

        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
