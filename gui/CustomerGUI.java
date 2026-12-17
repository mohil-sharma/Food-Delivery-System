package gui;

import common.models.*;
import common.models.MenuItem;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;

public class CustomerGUI extends JFrame {
    private common.interfaces.IUserService userService;
    private common.interfaces.IRestaurantService restaurantService;
    private common.interfaces.IOrderService orderService;

    private User currentUser;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    private List<OrderItem> cart;
    private Restaurant selectedRestaurant;

    public CustomerGUI(common.interfaces.IUserService userService,
            common.interfaces.IRestaurantService restaurantService, common.interfaces.IOrderService orderService) {
        this.userService = userService;
        this.restaurantService = restaurantService;
        this.orderService = orderService;
        this.cart = new ArrayList<>();

        initializeUI();
    }

    private void initializeUI() {
        setTitle("Food Delivery - Customer");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPanel(), "LOGIN");
        mainPanel.add(createRestaurantListPanel(), "RESTAURANTS");
        mainPanel.add(createMenuPanel(), "MENU");
        mainPanel.add(createCartPanel(), "CART");
        mainPanel.add(createOrdersPanel(), "ORDERS");

        add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(255, 87, 34));

        JPanel loginBox = new JPanel(new GridBagLayout());
        loginBox.setBackground(Color.WHITE);
        loginBox.setBorder(new EmptyBorder(40, 40, 40, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("🍕 Food Delivery");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(new Color(255, 120, 120));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        loginBox.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        loginBox.add(new JLabel("Email:"), gbc);

        JTextField emailField = new JTextField(20);
        emailField.setText("rahul@email.com");
        gbc.gridx = 1;
        loginBox.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        loginBox.add(new JLabel("Password:"), gbc);

        JPasswordField passwordField = new JPasswordField(20);
        passwordField.setText("password123");
        gbc.gridx = 1;
        loginBox.add(passwordField, gbc);

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(255, 120, 34));
        loginButton.setForeground(Color.BLACK);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        loginBox.add(loginButton, gbc);

        loginButton.addActionListener(e -> {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            try {
                currentUser = userService.authenticateUser(email, password);
                if (currentUser != null) {
                    JOptionPane.showMessageDialog(this, "Welcome, " + currentUser.getName() + "!");
                    cardLayout.show(mainPanel, "RESTAURANTS");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Connection Error: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(loginBox);
        return panel;
    }

    private JPanel createRestaurantListPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(255, 87, 34));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("🍽️ Restaurants");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        topBar.add(titleLabel, BorderLayout.WEST);

        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);

        JLabel walletLabel = new JLabel();
        walletLabel.setForeground(Color.BLACK);
        walletLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userPanel.add(walletLabel);

        JButton ordersButton = new JButton("My Orders");
        ordersButton.addActionListener(e -> cardLayout.show(mainPanel, "ORDERS"));
        userPanel.add(ordersButton);

        topBar.add(userPanel, BorderLayout.EAST);
        panel.add(topBar, BorderLayout.NORTH);

        // Restaurant list
        JPanel restaurantPanel = new JPanel();
        restaurantPanel.setLayout(new BoxLayout(restaurantPanel, BoxLayout.Y_AXIS));
        restaurantPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        try {
            List<Restaurant> restaurants = restaurantService.getAllRestaurants();
            for (Restaurant restaurant : restaurants) {
                JPanel restaurantCard = createRestaurantCard(restaurant);
                restaurantPanel.add(restaurantCard);
                restaurantPanel.add(Box.createVerticalStrut(15));
            }
        } catch (Exception e) {
            e.printStackTrace();
            restaurantPanel.add(new JLabel("Error loading restaurants: " + e.getMessage()));
        }

        JScrollPane scrollPane = new JScrollPane(restaurantPanel);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Update wallet label
        Timer timer = new Timer(1000, e -> {
            if (currentUser != null) {
                try {
                    User updatedUser = userService.getUserById(currentUser.getUserId());
                    if (updatedUser != null) {
                        currentUser = updatedUser;
                        walletLabel.setText("💰 Wallet: ₹" + String.format("%.2f", currentUser.getWalletBalance()));
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        timer.start();

        return panel;
    }

    private JPanel createRestaurantCard(Restaurant restaurant) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                new EmptyBorder(15, 15, 15, 15)));
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        infoPanel.setOpaque(false);

        JLabel nameLabel = new JLabel(restaurant.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        infoPanel.add(nameLabel);

        JLabel cuisineLabel = new JLabel(restaurant.getCuisine());
        cuisineLabel.setForeground(Color.BLACK);
        infoPanel.add(cuisineLabel);

        JLabel ratingLabel = new JLabel("⭐ " + restaurant.getRating());
        infoPanel.add(ratingLabel);

        card.add(infoPanel, BorderLayout.CENTER);

        JButton viewMenuButton = new JButton("View Menu");
        viewMenuButton.setBackground(new Color(255, 87, 34));
        viewMenuButton.setForeground(Color.BLACK);
        viewMenuButton.addActionListener(e -> {
            selectedRestaurant = restaurant;
            updateMenuPanel();
            cardLayout.show(mainPanel, "MENU");
        });
        card.add(viewMenuButton, BorderLayout.EAST);

        return card;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(255, 87, 34));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton backButton = new JButton("← Back");
        backButton.setForeground(Color.BLACK);
        backButton.setOpaque(false);
        backButton.setBorderPainted(false);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "RESTAURANTS"));
        topBar.add(backButton, BorderLayout.WEST);

        JLabel titleLabel = new JLabel();
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(titleLabel, BorderLayout.CENTER);

        JButton cartButton = new JButton("🛒 Cart (" + cart.size() + ")");
        cartButton.setBackground(new Color(76, 175, 80));
        cartButton.setForeground(Color.BLACK);
        cartButton.addActionListener(e -> {
            updateCartPanel();
            cardLayout.show(mainPanel, "CART");
        });
        topBar.add(cartButton, BorderLayout.EAST);

        panel.add(topBar, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(menuPanel);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Store reference for updates
        panel.putClientProperty("menuPanel", menuPanel);
        panel.putClientProperty("titleLabel", titleLabel);
        panel.putClientProperty("cartButton", cartButton);

        return panel;
    }

    private void updateMenuPanel() {
        JPanel menuPanelContainer = (JPanel) mainPanel.getComponent(2);
        JPanel menuPanel = (JPanel) menuPanelContainer.getClientProperty("menuPanel");
        JLabel titleLabel = (JLabel) menuPanelContainer.getClientProperty("titleLabel");
        JButton cartButton = (JButton) menuPanelContainer.getClientProperty("cartButton");

        titleLabel.setText(selectedRestaurant.getName());
        cartButton.setText("🛒 Cart (" + cart.size() + ")");

        menuPanel.removeAll();

        if (selectedRestaurant != null) {
            for (MenuItem item : selectedRestaurant.getMenu()) {
                JPanel itemCard = createMenuItemCard(item);
                menuPanel.add(itemCard);
                menuPanel.add(Box.createVerticalStrut(10));
            }
        }

        menuPanel.revalidate();
        menuPanel.repaint();
    }

    private JPanel createMenuItemCard(MenuItem item) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                new EmptyBorder(10, 10, 10, 10)));
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        infoPanel.setOpaque(false);

        JLabel nameLabel = new JLabel(item.getName() + " " + (item.isVeg() ? "🟢" : "🔴"));
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        infoPanel.add(nameLabel);

        JLabel descLabel = new JLabel(item.getDescription());
        descLabel.setForeground(Color.BLACK);
        infoPanel.add(descLabel);

        JLabel priceLabel = new JLabel("₹" + item.getPrice());
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        infoPanel.add(priceLabel);

        card.add(infoPanel, BorderLayout.CENTER);

        JButton addButton = new JButton("Add to Cart");
        addButton.setBackground(new Color(76, 175, 80));
        addButton.setForeground(Color.BLACK);
        addButton.addActionListener(e -> {
            cart.add(new OrderItem(item.getItemId(), item.getName(), 1, item.getPrice()));
            JOptionPane.showMessageDialog(this, item.getName() + " added to cart!");
            updateMenuPanel();
        });
        card.add(addButton, BorderLayout.EAST);

        return card;
    }

    private JPanel createCartPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(255, 87, 34));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton backButton = new JButton("← Back");
        backButton.setForeground(Color.WHITE);
        backButton.setOpaque(false);
        backButton.setBorderPainted(false);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        topBar.add(backButton, BorderLayout.WEST);

        JLabel titleLabel = new JLabel("🛒 Shopping Cart");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(titleLabel, BorderLayout.CENTER);

        panel.add(topBar, BorderLayout.NORTH);

        JPanel cartPanel = new JPanel();
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(cartPanel);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(new EmptyBorder(10, 20, 20, 20));

        JLabel totalLabel = new JLabel();
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        bottomPanel.add(totalLabel, BorderLayout.WEST);

        JButton placeOrderButton = new JButton("Place Order");
        placeOrderButton.setBackground(new Color(76, 175, 80));
        placeOrderButton.setForeground(Color.BLACK);
        placeOrderButton.setFont(new Font("Arial", Font.BOLD, 16));
        placeOrderButton.addActionListener(e -> placeOrder());
        bottomPanel.add(placeOrderButton, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        panel.putClientProperty("cartPanel", cartPanel);
        panel.putClientProperty("totalLabel", totalLabel);

        return panel;
    }

    private void updateCartPanel() {
        JPanel cartPanelContainer = (JPanel) mainPanel.getComponent(3);
        JPanel cartPanel = (JPanel) cartPanelContainer.getClientProperty("cartPanel");
        JLabel totalLabel = (JLabel) cartPanelContainer.getClientProperty("totalLabel");

        cartPanel.removeAll();

        double total = 0;
        for (OrderItem item : cart) {
            JPanel itemPanel = new JPanel(new BorderLayout());
            itemPanel.setBorder(new EmptyBorder(5, 0, 5, 0));
            itemPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

            JLabel itemLabel = new JLabel(item.getItemName() + " x" + item.getQuantity());
            itemPanel.add(itemLabel, BorderLayout.WEST);

            JLabel priceLabel = new JLabel("₹" + (item.getPrice() * item.getQuantity()));
            itemPanel.add(priceLabel, BorderLayout.EAST);

            cartPanel.add(itemPanel);
            total += item.getPrice() * item.getQuantity();
        }

        totalLabel.setText("Total: ₹" + String.format("%.2f", total));

        cartPanel.revalidate();
        cartPanel.repaint();
    }

    private void placeOrder() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty!");
            return;
        }

        if (currentUser == null || selectedRestaurant == null) {
            JOptionPane.showMessageDialog(this, "Error: User or restaurant not selected!");
            return;
        }

        double total = cart.stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();

        if (currentUser.getWalletBalance() < total) {
            JOptionPane.showMessageDialog(this, "Insufficient wallet balance!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String orderId = orderService.createOrder(
                    currentUser.getUserId(),
                    selectedRestaurant.getRestaurantId(),
                    currentUser.getAddress(),
                    new ArrayList<>(cart));

            JOptionPane.showMessageDialog(this, "Order placed successfully!\nOrder ID: " + orderId);
            cart.clear();
            cardLayout.show(mainPanel, "ORDERS");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to place order: " + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel createOrdersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(255, 87, 34));
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton backButton = new JButton("← Back");
        backButton.setForeground(Color.BLACK);
        backButton.setOpaque(false);
        backButton.setBorderPainted(false);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "RESTAURANTS"));
        topBar.add(backButton, BorderLayout.WEST);

        JLabel titleLabel = new JLabel("📦 My Orders");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        topBar.add(titleLabel, BorderLayout.CENTER);

        panel.add(topBar, BorderLayout.NORTH);

        JPanel ordersPanel = new JPanel();
        ordersPanel.setLayout(new BoxLayout(ordersPanel, BoxLayout.Y_AXIS));
        ordersPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JScrollPane scrollPane = new JScrollPane(ordersPanel);
        panel.add(scrollPane, BorderLayout.CENTER);

        panel.putClientProperty("ordersPanel", ordersPanel);

        // Auto-refresh timer
        Timer timer = new Timer(2000, e -> updateOrdersPanel());
        timer.start();

        return panel;
    }

    private void updateOrdersPanel() {
        if (currentUser == null)
            return;

        JPanel ordersPanelContainer = (JPanel) mainPanel.getComponent(4);
        JPanel ordersPanel = (JPanel) ordersPanelContainer.getClientProperty("ordersPanel");

        ordersPanel.removeAll();

        try {
            List<Order> orders = orderService.getOrdersByUser(currentUser.getUserId());

            if (orders.isEmpty()) {
                JLabel noOrdersLabel = new JLabel("No orders yet!");
                noOrdersLabel.setFont(new Font("Arial", Font.ITALIC, 16));
                noOrdersLabel.setForeground(Color.BLACK);
                ordersPanel.add(noOrdersLabel);
            } else {
                for (Order order : orders) {
                    JPanel orderCard = createOrderCard(order);
                    ordersPanel.add(orderCard);
                    ordersPanel.add(Box.createVerticalStrut(15));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            ordersPanel.add(new JLabel("Error loading orders: " + e.getMessage()));
        }

        ordersPanel.revalidate();
        ordersPanel.repaint();
    }

    private JPanel createOrderCard(Order order) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                new EmptyBorder(15, 15, 15, 15)));
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        JPanel infoPanel = new JPanel(new GridLayout(4, 1));
        infoPanel.setOpaque(false);

        JLabel orderIdLabel = new JLabel("Order #" + order.getOrderId());
        orderIdLabel.setFont(new Font("Arial", Font.BOLD, 16));
        infoPanel.add(orderIdLabel);

        try {
            Restaurant restaurant = restaurantService.getRestaurantById(order.getRestaurantId());
            JLabel restaurantLabel = new JLabel(restaurant != null ? restaurant.getName() : "Unknown Restaurant");
            infoPanel.add(restaurantLabel);
        } catch (Exception e) {
            infoPanel.add(new JLabel("Error loading restaurant info"));
        }

        JLabel totalLabel = new JLabel("Total: ₹" + order.getTotalAmount());
        infoPanel.add(totalLabel);

        JLabel statusLabel = new JLabel("Status: " + order.getStatus());
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setForeground(getStatusColor(order.getStatus()));
        infoPanel.add(statusLabel);

        card.add(infoPanel, BorderLayout.CENTER);

        return card;
    }

    private Color getStatusColor(Order.OrderStatus status) {
        switch (status) {
            case DELIVERED:
                return new Color(76, 175, 80);
            case CANCELLED:
                return Color.RED;
            case PENDING:
                return Color.ORANGE;
            default:
                return new Color(33, 150, 243);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // This will be called from main application
        });
    }
}
