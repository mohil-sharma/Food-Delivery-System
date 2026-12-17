import common.interfaces.*;
import gui.*;
import javax.swing.*;
import java.awt.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.RMIClientSocketFactory;
import java.rmi.server.RMISocketFactory;
import java.io.Serializable;
import java.io.IOException;
import java.net.Socket;
import java.net.ServerSocket;

public class FoodDeliveryClient {
    private static IUserService userService;
    private static IRestaurantService restaurantService;
    private static IOrderService orderService;
    private static IPaymentService paymentService;
    private static IDeliveryService deliveryService;

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java FoodDeliveryClient <host>[:port]");
            System.out.println("Defaulting to localhost:1099");
        }

        String input = (args.length < 1) ? "localhost:1099" : args[0];
        final String targetHost;
        final int targetPort;

        if (input.contains(":")) {
            String[] parts = input.split(":");
            targetHost = parts[0];
            targetPort = Integer.parseInt(parts[1]);
        } else {
            targetHost = input;
            targetPort = 1099;
        }

        try {
            System.out.println("Connecting to server at " + targetHost + ":" + targetPort + "...");

            // Set the custom socket factory for the entire JVM's RMI client operations
            // This ensures that even when stubs contain the wrong port (1099), we redirect
            // to Ngrok port
            if (targetPort != 1099 || !targetHost.equals("localhost")) {
                RMISocketFactory.setSocketFactory(new RMISocketFactory() {
                    @Override
                    public Socket createSocket(String h, int p) throws IOException {
                        // Redirect ALL RMI traffic to the target host/port provided in args
                        return new Socket(targetHost, targetPort);
                    }

                    @Override
                    public ServerSocket createServerSocket(int p) throws IOException {
                        return new ServerSocket(p);
                    }
                });
            }

            Registry registry = LocateRegistry.getRegistry(targetHost, targetPort);

            userService = (IUserService) registry.lookup("UserService");
            restaurantService = (IRestaurantService) registry.lookup("RestaurantService");
            orderService = (IOrderService) registry.lookup("OrderService");
            paymentService = (IPaymentService) registry.lookup("PaymentService");
            deliveryService = (IDeliveryService) registry.lookup("DeliveryService");

            System.out.println("✅ Connected to server!");

            showLauncherGUI();

        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Could not connect to server: " + e.getMessage(), "Connection Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void showLauncherGUI() {
        SwingUtilities.invokeLater(() -> {
            JFrame launcher = new JFrame("Food Delivery System - Client");
            launcher.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            launcher.setSize(500, 350);
            launcher.setLocationRelativeTo(null);

            JPanel panel = new JPanel(new GridBagLayout());
            panel.setBackground(new Color(33, 150, 243));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(15, 15, 15, 15);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            JLabel titleLabel = new JLabel("🍕 Food Delivery Client");
            titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
            titleLabel.setForeground(Color.WHITE);
            titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            panel.add(titleLabel, gbc);

            JButton customerButton = new JButton("🛒 Customer Portal");
            customerButton.setFont(new Font("Arial", Font.BOLD, 16));
            customerButton.setPreferredSize(new Dimension(200, 60));
            customerButton.addActionListener(e -> {
                CustomerGUI customerGUI = new CustomerGUI(userService, restaurantService, orderService);
                customerGUI.setVisible(true);
            });

            gbc.gridy = 1;
            gbc.gridwidth = 2;
            panel.add(customerButton, gbc);

            JButton adminButton = new JButton("👨‍💼 Admin Dashboard");
            adminButton.setFont(new Font("Arial", Font.BOLD, 16));
            adminButton.setPreferredSize(new Dimension(200, 60));
            adminButton.addActionListener(e -> {
                AdminDashboard adminDashboard = new AdminDashboard(
                        userService, restaurantService, orderService,
                        deliveryService, paymentService);
                adminDashboard.setVisible(true);
            });

            gbc.gridy = 2;
            panel.add(adminButton, gbc);

            launcher.add(panel);
            launcher.setVisible(true);
        });
    }
}
