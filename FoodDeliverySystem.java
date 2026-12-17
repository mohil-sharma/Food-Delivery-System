import services.*;
import gui.*;
import javax.swing.*;
import java.awt.*;

public class FoodDeliverySystem {

    private UserService userService;
    private RestaurantService restaurantService;
    private OrderService orderService;
    private PaymentService paymentService;
    private DeliveryService deliveryService;
    private NotificationService notificationService;

    public FoodDeliverySystem() {
        System.out.println("===========================================");
        System.out.println("  DISTRIBUTED FOOD DELIVERY SYSTEM");
        System.out.println("===========================================\n");

        initializeServices();
        startServices();
        showLauncherGUI();
    }

    private void initializeServices() {
        System.out.println("Initializing services...\n");

        try {
            userService = new UserService();
            restaurantService = new RestaurantService();
            orderService = new OrderService();
            paymentService = new PaymentService();
            deliveryService = new DeliveryService();
            notificationService = new NotificationService();

            System.out.println("✅ All services initialized\n");
        } catch (java.rmi.RemoteException e) {
            e.printStackTrace();
            System.err.println("❌ Failed to initialize services: " + e.getMessage());
            System.exit(1);
        }
    }

    private void startServices() {
        System.out.println("Starting distributed services...\n");

        Thread userThread = new Thread(userService, "UserService");
        Thread restaurantThread = new Thread(restaurantService, "RestaurantService");
        Thread orderThread = new Thread(orderService, "OrderService");
        Thread paymentThread = new Thread(paymentService, "PaymentService");
        Thread deliveryThread = new Thread(deliveryService, "DeliveryService");
        Thread notificationThread = new Thread(notificationService, "NotificationService");

        userThread.start();
        restaurantThread.start();
        orderThread.start();
        paymentThread.start();
        deliveryThread.start();
        notificationThread.start();

        System.out.println("✅ All services are running in parallel\n");
        System.out.println("===========================================\n");
    }

    private void showLauncherGUI() {
        SwingUtilities.invokeLater(() -> {
            JFrame launcher = new JFrame("Food Delivery System - Launcher");
            launcher.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            launcher.setSize(600, 400);
            launcher.setLocationRelativeTo(null);

            JPanel panel = new JPanel(new GridBagLayout());
            panel.setBackground(new Color(255, 87, 34));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(20, 20, 20, 20);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            JLabel titleLabel = new JLabel("🍕 Food Delivery System");
            titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
            titleLabel.setForeground(Color.WHITE);
            titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            panel.add(titleLabel, gbc);

            JLabel subtitleLabel = new JLabel("Distributed Architecture Demo");
            subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 18));
            subtitleLabel.setForeground(Color.WHITE);
            subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
            gbc.gridy = 1;
            panel.add(subtitleLabel, gbc);

            gbc.gridwidth = 1;
            gbc.gridy = 2;
            gbc.insets = new Insets(40, 20, 10, 10);

            JButton customerButton = new JButton("🛒 Customer Portal");
            customerButton.setFont(new Font("Arial", Font.BOLD, 18));
            customerButton.setBackground(new Color(76, 175, 80));
            customerButton.setForeground(Color.BLACK);
            customerButton.setFocusPainted(false);
            customerButton.setPreferredSize(new Dimension(250, 80));
            customerButton.addActionListener(e -> {
                CustomerGUI customerGUI = new CustomerGUI(userService, restaurantService, orderService);
                customerGUI.setVisible(true);
            });
            panel.add(customerButton, gbc);

            gbc.gridx = 1;
            gbc.insets = new Insets(40, 10, 10, 20);

            JButton adminButton = new JButton("👨‍💼 Admin Dashboard");
            adminButton.setFont(new Font("Arial", Font.BOLD, 18));
            adminButton.setBackground(new Color(33, 150, 243));
            adminButton.setForeground(Color.BLACK);
            adminButton.setFocusPainted(false);
            adminButton.setPreferredSize(new Dimension(250, 80));
            adminButton.addActionListener(e -> {
                AdminDashboard adminDashboard = new AdminDashboard(
                        userService, restaurantService, orderService,
                        deliveryService, paymentService);
                adminDashboard.setVisible(true);
            });
            panel.add(adminButton, gbc);

            gbc.gridx = 0;
            gbc.gridy = 3;
            gbc.gridwidth = 2;
            gbc.insets = new Insets(20, 20, 20, 20);

            JLabel infoLabel = new JLabel("<html><center>Services Running:<br/>" +
                    "UserService • RestaurantService • OrderService<br/>" +
                    "PaymentService • DeliveryService • NotificationService</center></html>");
            infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            infoLabel.setForeground(Color.WHITE);
            infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
            panel.add(infoLabel, gbc);

            launcher.add(panel);
            launcher.setVisible(true);

            System.out.println("🚀 GUI Launcher started!");
            System.out.println("Choose an interface to interact with the system.\n");
        });
    }

    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Start the application
        new FoodDeliverySystem();
    }
}
