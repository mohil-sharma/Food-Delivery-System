# Distributed Online Food Delivery System

## Project Overview

A comprehensive distributed food delivery system built using Java, implementing a microservices architecture where different services work independently and communicate through message passing.

## System Architecture

### Services (Microservices)

1. **User Service** - Manages user registration, authentication, and wallet operations
2. **Restaurant Service** - Handles restaurant listings and menu management
3. **Order Service** - Processes food orders and manages order lifecycle
4. **Payment Service** - Handles payment processing and transactions
5. **Delivery Service** - Manages delivery personnel and order assignments
6. **Notification Service** - Sends notifications to users about order status

### Communication Layer

- **Message Queue**: Asynchronous message passing between services
- **Message Format**: Standardized message objects with type, sender, receiver, and payload
- **Parallel Processing**: All services run in separate threads, processing requests simultaneously

### User Interfaces

1. **Customer Portal** - For placing orders, browsing restaurants, and tracking deliveries
2. **Admin Dashboard** - For monitoring all system activities and statistics

## Project Structure

```
FoodDeliverySystem/
├── common/
│   ├── Message.java                 # Message object for inter-service communication
│   ├── MessageQueue.java            # Message queue implementation
│   └── models/
│       ├── User.java                # User entity
│       ├── Restaurant.java          # Restaurant entity
│       ├── MenuItem.java            # Menu item entity
│       ├── Order.java               # Order entity
│       ├── OrderItem.java           # Order item entity
│       ├── DeliveryPerson.java      # Delivery person entity
│       └── Payment.java             # Payment entity
├── services/
│   ├── UserService.java             # User management service
│   ├── RestaurantService.java       # Restaurant management service
│   ├── OrderService.java            # Order processing service
│   ├── PaymentService.java          # Payment processing service
│   ├── DeliveryService.java         # Delivery management service
│   └── NotificationService.java     # Notification service
├── gui/
│   ├── CustomerGUI.java             # Customer interface
│   └── AdminDashboard.java          # Admin monitoring interface
├── FoodDeliverySystem.java          # Main application
├── compile.sh                        # Compilation script
└── run.sh                            # Execution script
```

## Features Implemented

### 1. Distributed Architecture
- ✅ Independent services running in parallel
- ✅ Asynchronous message-based communication
- ✅ Loosely coupled microservices
- ✅ Concurrent request handling

### 2. Core Functionality
- ✅ User registration and authentication
- ✅ Restaurant browsing and search
- ✅ Menu viewing with detailed items
- ✅ Shopping cart management
- ✅ Order placement and tracking
- ✅ Automatic payment processing
- ✅ Delivery person assignment
- ✅ Real-time order status updates
- ✅ Wallet-based payments
- ✅ Notifications system

### 3. User Interfaces
- ✅ Intuitive customer portal with modern UI
- ✅ Comprehensive admin dashboard
- ✅ Real-time data updates
- ✅ Color-coded status indicators
- ✅ Responsive design

### 4. Data Management
- ✅ In-memory data storage for all services
- ✅ Sample data initialization
- ✅ Thread-safe concurrent data structures
- ✅ Real-time statistics

## How It Works

### Order Flow

1. **Customer logs in** → UserService authenticates
2. **Browse restaurants** → RestaurantService provides listings
3. **Add items to cart** → Local cart management
4. **Place order** → OrderService creates order
5. **Process payment** → PaymentService handles transaction
   - Updates user wallet via UserService
   - Sends confirmation to OrderService
6. **Assign delivery** → DeliveryService assigns available person
7. **Update status** → Real-time updates through NotificationService
8. **Track delivery** → Status changes: PREPARING → PICKED_UP → DELIVERED

### Inter-Service Communication

```
OrderService → PaymentService: "PROCESS_PAYMENT"
PaymentService → UserService: "UPDATE_WALLET"
PaymentService → OrderService: "PAYMENT_SUCCESS"
OrderService → DeliveryService: "ASSIGN_DELIVERY"
DeliveryService → OrderService: "DELIVERY_ASSIGNED"
OrderService → NotificationService: "SEND_NOTIFICATION"
```

## Installation & Setup

### Prerequisites
- Java JDK 8 or higher
- Linux/Unix environment (or Git Bash on Windows)

### Compilation

```bash
cd FoodDeliverySystem
./compile.sh
```

This will compile all Java files and place the .class files in the `bin` directory.

### Execution

```bash
./run.sh
```

This will start the distributed system and launch the GUI launcher.

## Usage Guide

### Customer Portal

1. **Login Screen**
   - Default credentials provided:
     - Email: rahul@email.com
     - Password: password123
   - Or use priya@email.com, amit@email.com

2. **Restaurant Browsing**
   - View all available restaurants
   - Check ratings and cuisine types
   - Click "View Menu" to see offerings

3. **Ordering Food**
   - Browse menu items
   - Add items to cart
   - View cart summary
   - Place order (if sufficient wallet balance)

4. **Order Tracking**
   - View order history
   - Track real-time order status
   - See delivery progress

### Admin Dashboard

1. **Overview Tab**
   - Total users, orders, restaurants
   - Active orders count
   - Total revenue
   - Available delivery personnel

2. **Orders Tab**
   - View all orders in the system
   - See order details and status
   - Monitor payment information

3. **Users Tab**
   - View all registered users
   - Check wallet balances
   - User contact information

4. **Restaurants Tab**
   - List of all restaurants
   - Menu item counts
   - Restaurant ratings

5. **Delivery Tab**
   - All delivery personnel
   - Current assignments
   - Availability status

6. **Payments Tab**
   - All payment transactions
   - Transaction IDs
   - Payment status

## Technical Highlights

### Distributed Computing Concepts

1. **Microservices Architecture**
   - Each service is independent and self-contained
   - Services communicate only through messages
   - No direct service-to-service coupling

2. **Parallel Processing**
   - All services run in separate threads
   - Concurrent request handling
   - Non-blocking operations

3. **Message Passing**
   - Asynchronous communication
   - Message queue for buffering
   - Type-safe message format

4. **Thread Safety**
   - ConcurrentHashMap for shared data
   - Synchronized access where needed
   - Thread-safe collections

### Design Patterns Used

- **Singleton Pattern**: MessageQueue
- **Observer Pattern**: Status updates and notifications
- **MVC Pattern**: GUI components
- **Factory Pattern**: Object creation in services

## Sample Data

### Pre-loaded Users
- Rahul Kumar (rahul@email.com)
- Priya Sharma (priya@email.com)
- Amit Patel (amit@email.com)

All users have:
- Password: password123
- Initial wallet balance: ₹1000

### Pre-loaded Restaurants
1. **Spice Garden** (Indian) - 4.5⭐
2. **Dragon Wok** (Chinese) - 4.3⭐
3. **Pizza Palace** (Italian) - 4.7⭐
4. **Dosa Corner** (South Indian) - 4.4⭐

Each restaurant has 4-5 menu items.

### Pre-loaded Delivery Personnel
- 5 delivery persons with bikes
- Real-time status tracking
- Automatic assignment based on availability

## Performance Features

- **Concurrent Users**: Supports multiple simultaneous users
- **Parallel Orders**: Can process multiple orders simultaneously
- **Real-time Updates**: GUI refreshes every 2-3 seconds
- **Efficient Messaging**: Queue-based asynchronous communication
- **Responsive UI**: Smooth user experience with proper threading

## Extensibility

The system is designed to be easily extended:

1. **Add New Services**: Create new service classes implementing Runnable
2. **Add Message Types**: Define new message types in Message class
3. **Database Integration**: Replace in-memory storage with actual databases
4. **REST API**: Can be exposed as REST endpoints
5. **More Interfaces**: Add restaurant owner portal, delivery app, etc.

## Educational Value

This project demonstrates:
- Distributed system design
- Microservices architecture
- Inter-service communication
- Concurrent programming in Java
- GUI development with Swing
- Real-world application modeling
- Event-driven architecture

## Future Enhancements

- Database persistence (MySQL/PostgreSQL)
- RESTful API layer
- Mobile app integration
- GPS tracking for delivery
- Rating and review system
- Advanced search and filters
- Promotional codes and offers
- Multiple payment methods
- Email/SMS notifications
- Order scheduling

## Testing the System

1. **Order Flow Test**
   - Login as customer
   - Browse restaurants
   - Add items to cart
   - Place order
   - Watch status updates in real-time

2. **Concurrent Processing Test**
   - Open multiple customer windows
   - Place orders simultaneously
   - Observe parallel processing in console

3. **Service Communication Test**
   - Monitor console output
   - Watch message passing between services
   - Observe service coordination

## Troubleshooting

**Compilation Issues:**
- Ensure Java JDK is installed
- Check Java version: `java -version`
- Verify JAVA_HOME is set

**Runtime Issues:**
- Make sure scripts are executable: `chmod +x *.sh`
- Check if all .class files are in bin directory
- Restart if services hang

**GUI Issues:**
- Ensure X11 forwarding is enabled (for remote systems)
- Check display settings
- Try different look and feel

## Project Team Information

**Course**: Distributed Computing  
**Objective**: Design and implement a distributed online food delivery system

## License

This is an educational project for academic purposes.

---

**Built with ❤️ for learning distributed systems**
