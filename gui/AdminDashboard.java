package gui;

import javax.swing.table.DefaultTableModel;
import services.*;
import common.models.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;

public class AdminDashboard extends JFrame {
    private common.interfaces.IUserService userService;
    private common.interfaces.IRestaurantService restaurantService;
    private common.interfaces.IOrderService orderService;
    private common.interfaces.IDeliveryService deliveryService;
    private common.interfaces.IPaymentService paymentService;

    private CardLayout cardLayout;
    private JPanel mainContentPanel;

    public AdminDashboard(common.interfaces.IUserService userService,
            common.interfaces.IRestaurantService restaurantService,
            common.interfaces.IOrderService orderService, common.interfaces.IDeliveryService deliveryService,
            common.interfaces.IPaymentService paymentService) {
        this.userService = userService;
        this.restaurantService = restaurantService;
        this.orderService = orderService;
        this.deliveryService = deliveryService;
        this.paymentService = paymentService;

        initializeUI();
    }

    private void initializeUI() {
        setTitle("Admin Dashboard - Food Delivery System");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("📊 Overview", createOverviewPanel());
        tabbedPane.addTab("📦 Orders", createOrdersPanel());
        tabbedPane.addTab("👥 Users", createUsersPanel());
        tabbedPane.addTab("🍽️ Restaurants", createRestaurantsPanel());
        tabbedPane.addTab("🚴 Delivery", createDeliveryPanel());
        tabbedPane.addTab("💳 Payments", createPaymentsPanel());

        add(tabbedPane);

        // Auto-refresh timer
        Timer timer = new Timer(3000, e -> refreshData());
        timer.start();
    }

    private JPanel createOverviewPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 20, 20));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel totalUsersLabel = new JLabel("0");
        JLabel totalOrdersLabel = new JLabel("0");
        JLabel totalRestaurantsLabel = new JLabel("0");
        JLabel activeOrdersLabel = new JLabel("0");
        JLabel totalRevenueLabel = new JLabel("₹0");
        JLabel availableDeliveryLabel = new JLabel("0");

        panel.add(createStatCard("Total Users", totalUsersLabel, new Color(33, 150, 243)));
        panel.add(createStatCard("Total Orders", totalOrdersLabel, new Color(76, 175, 80)));
        panel.add(createStatCard("Restaurants", totalRestaurantsLabel, new Color(255, 152, 0)));
        panel.add(createStatCard("Active Orders", activeOrdersLabel, new Color(156, 39, 176)));
        panel.add(createStatCard("Total Revenue", totalRevenueLabel, new Color(0, 150, 136)));
        panel.add(createStatCard("Available Delivery", availableDeliveryLabel, new Color(244, 67, 54)));

        panel.putClientProperty("totalUsersLabel", totalUsersLabel);
        panel.putClientProperty("totalOrdersLabel", totalOrdersLabel);
        panel.putClientProperty("totalRestaurantsLabel", totalRestaurantsLabel);
        panel.putClientProperty("activeOrdersLabel", activeOrdersLabel);
        panel.putClientProperty("totalRevenueLabel", totalRevenueLabel);
        panel.putClientProperty("availableDeliveryLabel", availableDeliveryLabel);

        return panel;
    }

    private JPanel createStatCard(String title, JLabel valueLabel, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        card.add(titleLabel, BorderLayout.NORTH);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private JPanel createOrdersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(76, 175, 80));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("📦 All Orders");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topBar.add(titleLabel, BorderLayout.WEST);

        panel.add(topBar, BorderLayout.NORTH);

        String[] columnNames = { "Order ID", "User", "Restaurant", "Amount", "Status", "Payment ID" };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        panel.putClientProperty("tableModel", tableModel);

        return panel;
    }

    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(33, 150, 243));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("👥 All Users");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topBar.add(titleLabel, BorderLayout.WEST);

        panel.add(topBar, BorderLayout.NORTH);

        String[] columnNames = { "User ID", "Name", "Email", "Phone", "Wallet Balance" };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        panel.putClientProperty("tableModel", tableModel);

        return panel;
    }

    private JPanel createRestaurantsPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(255, 152, 0));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("🍽️ All Restaurants");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topBar.add(titleLabel, BorderLayout.WEST);

        panel.add(topBar, BorderLayout.NORTH);

        String[] columnNames = { "Restaurant ID", "Name", "Cuisine", "Rating", "Menu Items", "Status" };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        panel.putClientProperty("tableModel", tableModel);

        return panel;
    }

    private JPanel createDeliveryPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(156, 39, 176));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("🚴 Delivery Personnel");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topBar.add(titleLabel, BorderLayout.WEST);

        panel.add(topBar, BorderLayout.NORTH);

        String[] columnNames = { "Delivery ID", "Name", "Phone", "Vehicle", "Status", "Current Order", "Rating" };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        panel.putClientProperty("tableModel", tableModel);

        return panel;
    }

    private JPanel createPaymentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(0, 150, 136));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("💳 All Payments");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        topBar.add(titleLabel, BorderLayout.WEST);

        panel.add(topBar, BorderLayout.NORTH);

        String[] columnNames = { "Payment ID", "Order ID", "User ID", "Amount", "Method", "Status", "Transaction ID" };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        panel.putClientProperty("tableModel", tableModel);

        return panel;
    }

    private void refreshData() {
        refreshOverview();
        refreshOrders();
        refreshUsers();
        refreshRestaurants();
        refreshDelivery();
        refreshPayments();
    }

    private void refreshOverview() {
        try {
            Component[] components = ((JPanel) ((JTabbedPane) getContentPane().getComponent(0)).getComponentAt(0))
                    .getComponents();
            JPanel overviewPanel = (JPanel) ((JTabbedPane) getContentPane().getComponent(0)).getComponentAt(0);

            JLabel totalUsersLabel = (JLabel) overviewPanel.getClientProperty("totalUsersLabel");
            JLabel totalOrdersLabel = (JLabel) overviewPanel.getClientProperty("totalOrdersLabel");
            JLabel totalRestaurantsLabel = (JLabel) overviewPanel.getClientProperty("totalRestaurantsLabel");
            JLabel activeOrdersLabel = (JLabel) overviewPanel.getClientProperty("activeOrdersLabel");
            JLabel totalRevenueLabel = (JLabel) overviewPanel.getClientProperty("totalRevenueLabel");
            JLabel availableDeliveryLabel = (JLabel) overviewPanel.getClientProperty("availableDeliveryLabel");

            totalUsersLabel.setText(String.valueOf(userService.getAllUsers().size()));
            totalOrdersLabel.setText(String.valueOf(orderService.getAllOrders().size()));
            totalRestaurantsLabel.setText(String.valueOf(restaurantService.getAllRestaurants().size()));

            long activeOrders = orderService.getAllOrders().values().stream()
                    .filter(o -> o.getStatus() != Order.OrderStatus.DELIVERED
                            && o.getStatus() != Order.OrderStatus.CANCELLED)
                    .count();
            activeOrdersLabel.setText(String.valueOf(activeOrders));

            double totalRevenue = paymentService.getAllPayments().values().stream()
                    .filter(p -> p.getStatus() == Payment.PaymentStatus.SUCCESS)
                    .mapToDouble(Payment::getAmount)
                    .sum();
            totalRevenueLabel.setText("₹" + String.format("%.2f", totalRevenue));

            long availableDelivery = deliveryService.getAllDeliveryPersons().stream()
                    .filter(d -> d.getStatus() == DeliveryPerson.DeliveryStatus.AVAILABLE)
                    .count();
            availableDeliveryLabel.setText(String.valueOf(availableDelivery));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void refreshOrders() {
        try {
            JPanel ordersPanel = (JPanel) ((JTabbedPane) getContentPane().getComponent(0)).getComponentAt(1);
            DefaultTableModel tableModel = (DefaultTableModel) ordersPanel.getClientProperty("tableModel");

            tableModel.setRowCount(0);

            for (Order order : orderService.getAllOrders().values()) {
                User user = userService.getUserById(order.getUserId());
                Restaurant restaurant = restaurantService.getRestaurantById(order.getRestaurantId());

                tableModel.addRow(new Object[] {
                        order.getOrderId(),
                        user != null ? user.getName() : "Unknown",
                        restaurant != null ? restaurant.getName() : "Unknown",
                        "₹" + order.getTotalAmount(),
                        order.getStatus(),
                        order.getPaymentId() != null ? order.getPaymentId() : "N/A"
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void refreshUsers() {
        try {
            JPanel usersPanel = (JPanel) ((JTabbedPane) getContentPane().getComponent(0)).getComponentAt(2);
            DefaultTableModel tableModel = (DefaultTableModel) usersPanel.getClientProperty("tableModel");

            tableModel.setRowCount(0);

            for (User user : userService.getAllUsers().values()) {
                tableModel.addRow(new Object[] {
                        user.getUserId(),
                        user.getName(),
                        user.getEmail(),
                        user.getPhone(),
                        "₹" + String.format("%.2f", user.getWalletBalance())
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void refreshRestaurants() {
        try {
            JPanel restaurantsPanel = (JPanel) ((JTabbedPane) getContentPane().getComponent(0)).getComponentAt(3);
            DefaultTableModel tableModel = (DefaultTableModel) restaurantsPanel.getClientProperty("tableModel");

            tableModel.setRowCount(0);

            for (Restaurant restaurant : restaurantService.getAllRestaurants()) {
                tableModel.addRow(new Object[] {
                        restaurant.getRestaurantId(),
                        restaurant.getName(),
                        restaurant.getCuisine(),
                        restaurant.getRating() + " ⭐",
                        restaurant.getMenu().size(),
                        restaurant.isOpen() ? "Open" : "Closed"
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void refreshDelivery() {
        try {
            JPanel deliveryPanel = (JPanel) ((JTabbedPane) getContentPane().getComponent(0)).getComponentAt(4);
            DefaultTableModel tableModel = (DefaultTableModel) deliveryPanel.getClientProperty("tableModel");

            tableModel.setRowCount(0);

            for (DeliveryPerson person : deliveryService.getAllDeliveryPersons()) {
                tableModel.addRow(new Object[] {
                        person.getDeliveryPersonId(),
                        person.getName(),
                        person.getPhone(),
                        person.getVehicleNumber(),
                        person.getStatus(),
                        person.getCurrentOrderId() != null ? person.getCurrentOrderId() : "None",
                        person.getRating() + " ⭐"
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void refreshPayments() {
        try {
            JPanel paymentsPanel = (JPanel) ((JTabbedPane) getContentPane().getComponent(0)).getComponentAt(5);
            DefaultTableModel tableModel = (DefaultTableModel) paymentsPanel.getClientProperty("tableModel");

            tableModel.setRowCount(0);

            for (Payment payment : paymentService.getAllPayments().values()) {
                tableModel.addRow(new Object[] {
                        payment.getPaymentId(),
                        payment.getOrderId(),
                        payment.getUserId(),
                        "₹" + payment.getAmount(),
                        payment.getMethod(),
                        payment.getStatus(),
                        payment.getTransactionId()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
