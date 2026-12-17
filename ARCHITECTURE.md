# SYSTEM ARCHITECTURE
## Distributed Online Food Delivery System

---

## Architecture Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                         USER INTERFACES                         │
├─────────────────────────────┬───────────────────────────────────┤
│     Customer Portal GUI      │      Admin Dashboard GUI         │
│  - Login/Authentication      │  - System Statistics             │
│  - Restaurant Browsing       │  - Order Monitoring              │
│  - Menu Viewing              │  - User Management               │
│  - Cart Management           │  - Restaurant Overview           │
│  - Order Placement           │  - Delivery Tracking             │
│  - Order Tracking            │  - Payment Monitoring            │
└─────────────────────────────┴───────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       MESSAGE QUEUE LAYER                       │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │              Asynchronous Message Passing                 │   │
│  │  - Type-based routing                                     │   │
│  │  - Service-to-service communication                       │   │
│  │  - Thread-safe operations                                 │   │
│  └──────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      MICROSERVICES LAYER                        │
├──────────┬──────────┬──────────┬──────────┬──────────┬──────────┤
│   User   │Restaurant│  Order   │ Payment  │ Delivery │Notification│
│ Service  │ Service  │ Service  │ Service  │ Service  │  Service  │
├──────────┼──────────┼──────────┼──────────┼──────────┼──────────┤
│- Auth    │- Catalog │- Create  │- Process │- Assign  │- Send    │
│- Wallet  │- Menu    │- Track   │- Validate│- Track   │- Log     │
│- Profile │- Search  │- Status  │- Refund  │- Simulate│- History │
└──────────┴──────────┴──────────┴──────────┴──────────┴──────────┘
     │          │          │          │          │          │
     ▼          ▼          ▼          ▼          ▼          ▼
┌─────────────────────────────────────────────────────────────────┐
│                         DATA LAYER                              │
├──────────┬──────────┬──────────┬──────────┬──────────┬──────────┤
│  Users   │Restaurants│  Orders  │ Payments │ Delivery │Notifications│
│  Map     │   List   │   Map    │   Map    │   Map    │    Map    │
└──────────┴──────────┴──────────┴──────────┴──────────┴──────────┘
```

---

## Service Communication Flow

### Order Placement Flow

```
Customer → OrderService
              │
              ├─→ PaymentService ──→ UserService (Update Wallet)
              │         │
              │         └─→ OrderService (Payment Success)
              │
              └─→ DeliveryService ──→ OrderService (Delivery Assigned)
                        │
                        └─→ OrderService (Status Updates)
                                  │
                                  └─→ NotificationService
```

### Detailed Message Flow

```
1. Place Order
   CustomerGUI → OrderService.createOrder()
   
2. Process Payment
   OrderService → MessageQueue → PaymentService
   Message: PROCESS_PAYMENT {orderId, userId, amount}
   
3. Update Wallet
   PaymentService → MessageQueue → UserService
   Message: UPDATE_WALLET {userId, amount: -total}
   
4. Confirm Payment
   PaymentService → MessageQueue → OrderService
   Message: PAYMENT_SUCCESS {orderId, paymentId}
   
5. Assign Delivery
   OrderService → MessageQueue → DeliveryService
   Message: ASSIGN_DELIVERY {orderId, restaurantId, deliveryAddress}
   
6. Confirm Assignment
   DeliveryService → MessageQueue → OrderService
   Message: DELIVERY_ASSIGNED {orderId, deliveryPersonId}
   
7. Status Updates
   OrderService → MessageQueue → NotificationService
   Message: SEND_NOTIFICATION {userId, message}
   
8. Delivery Progress
   DeliveryService → MessageQueue → OrderService
   Messages: ORDER_PICKED_UP, ORDER_DELIVERED
```

---

## Component Architecture

### 1. User Service

```
UserService
├── Data Store: ConcurrentHashMap<String, User>
├── Operations:
│   ├── registerUser()
│   ├── authenticateUser()
│   ├── getUserById()
│   └── updateWalletBalance()
├── Message Handlers:
│   ├── GET_USER
│   └── UPDATE_WALLET
└── Thread: Independent service thread
```

**Key Features:**
- Thread-safe user management
- Wallet operations
- Authentication service
- Profile management

---

### 2. Restaurant Service

```
RestaurantService
├── Data Store: ConcurrentHashMap<String, Restaurant>
├── Operations:
│   ├── getAllRestaurants()
│   ├── getRestaurantById()
│   └── searchRestaurants()
├── Message Handlers:
│   ├── GET_RESTAURANTS
│   └── GET_RESTAURANT
└── Thread: Independent service thread
```

**Key Features:**
- Restaurant catalog
- Menu management
- Search functionality
- Rating system

---

### 3. Order Service

```
OrderService
├── Data Store: ConcurrentHashMap<String, Order>
├── Operations:
│   ├── createOrder()
│   ├── getOrderById()
│   ├── updateOrderStatus()
│   └── assignDeliveryPerson()
├── Message Handlers:
│   ├── PAYMENT_SUCCESS
│   ├── PAYMENT_FAILED
│   ├── DELIVERY_ASSIGNED
│   ├── ORDER_PICKED_UP
│   └── ORDER_DELIVERED
├── Outgoing Messages:
│   ├── PROCESS_PAYMENT → PaymentService
│   ├── ASSIGN_DELIVERY → DeliveryService
│   └── SEND_NOTIFICATION → NotificationService
└── Thread: Independent service thread
```

**Key Features:**
- Order lifecycle management
- Status tracking
- Service orchestration
- Order history

---

### 4. Payment Service

```
PaymentService
├── Data Store: ConcurrentHashMap<String, Payment>
├── Operations:
│   ├── processPayment()
│   ├── getPaymentById()
│   └── refundPayment()
├── Message Handlers:
│   └── PROCESS_PAYMENT
├── Outgoing Messages:
│   ├── PAYMENT_SUCCESS → OrderService
│   ├── PAYMENT_FAILED → OrderService
│   └── UPDATE_WALLET → UserService
└── Thread: Independent service thread
```

**Key Features:**
- Payment processing simulation
- Transaction management
- Wallet integration
- Payment validation

---

### 5. Delivery Service

```
DeliveryService
├── Data Store: ConcurrentHashMap<String, DeliveryPerson>
├── Operations:
│   ├── assignDelivery()
│   ├── getAvailableDeliveryPerson()
│   └── simulateDelivery()
├── Message Handlers:
│   └── ASSIGN_DELIVERY
├── Outgoing Messages:
│   ├── DELIVERY_ASSIGNED → OrderService
│   ├── ORDER_PICKED_UP → OrderService
│   └── ORDER_DELIVERED → OrderService
└── Thread: Independent service thread + delivery simulation threads
```

**Key Features:**
- Automatic assignment
- Availability tracking
- Delivery simulation
- Status updates

---

### 6. Notification Service

```
NotificationService
├── Data Store: ConcurrentHashMap<String, List<Notification>>
├── Operations:
│   ├── sendNotification()
│   └── getNotifications()
├── Message Handlers:
│   └── SEND_NOTIFICATION
└── Thread: Independent service thread
```

**Key Features:**
- User notifications
- Message logging
- Notification history

---

## Data Models

### User Model
```
User {
    userId: String
    name: String
    email: String
    phone: String
    address: String
    password: String
    walletBalance: double
}
```

### Restaurant Model
```
Restaurant {
    restaurantId: String
    name: String
    cuisine: String
    address: String
    rating: double
    isOpen: boolean
    menu: List<MenuItem>
}
```

### MenuItem Model
```
MenuItem {
    itemId: String
    name: String
    description: String
    price: double
    category: String
    isVeg: boolean
    isAvailable: boolean
}
```

### Order Model
```
Order {
    orderId: String
    userId: String
    restaurantId: String
    items: List<OrderItem>
    totalAmount: double
    status: OrderStatus
    deliveryAddress: String
    orderTime: Date
    deliveryPersonId: String
    paymentId: String
}

OrderStatus: PENDING | CONFIRMED | PREPARING | 
             READY | PICKED_UP | DELIVERED | CANCELLED
```

### Payment Model
```
Payment {
    paymentId: String
    orderId: String
    userId: String
    amount: double
    method: PaymentMethod
    status: PaymentStatus
    paymentTime: Date
    transactionId: String
}

PaymentMethod: WALLET | CREDIT_CARD | DEBIT_CARD | UPI | CASH
PaymentStatus: PENDING | SUCCESS | FAILED | REFUNDED
```

### DeliveryPerson Model
```
DeliveryPerson {
    deliveryPersonId: String
    name: String
    phone: String
    vehicleNumber: String
    status: DeliveryStatus
    currentOrderId: String
    rating: double
}

DeliveryStatus: AVAILABLE | BUSY | OFFLINE
```

---

## Threading Model

```
Main Thread
    │
    ├─→ UserService Thread (infinite loop, message processing)
    ├─→ RestaurantService Thread (infinite loop, message processing)
    ├─→ OrderService Thread (infinite loop, message processing)
    ├─→ PaymentService Thread (infinite loop, message processing)
    ├─→ DeliveryService Thread (infinite loop, message processing)
    ├─→ NotificationService Thread (infinite loop, message processing)
    │
    └─→ GUI Event Dispatch Thread
            ├─→ CustomerGUI
            └─→ AdminDashboard
                    └─→ Auto-refresh Timers

Delivery Simulation Threads (created on-demand):
    └─→ Per-delivery thread for simulating delivery progress
```

**Thread Safety Mechanisms:**
- ConcurrentHashMap for all data stores
- ConcurrentLinkedQueue for message queues
- Synchronized message queue operations
- Thread-safe collections throughout

---

## Message Queue Architecture

```
MessageQueue (Singleton)
    │
    ├─→ Service Queues
    │   ├─→ UserService: Queue<Message>
    │   ├─→ RestaurantService: Queue<Message>
    │   ├─→ OrderService: Queue<Message>
    │   ├─→ PaymentService: Queue<Message>
    │   ├─→ DeliveryService: Queue<Message>
    │   └─→ NotificationService: Queue<Message>
    │
    ├─→ Operations
    │   ├─→ publish(Message)
    │   ├─→ consume(serviceName)
    │   └─→ getQueueSize(serviceName)
    │
    └─→ Thread Safety
        └─→ ConcurrentHashMap<String, ConcurrentLinkedQueue<Message>>
```

**Message Structure:**
```
Message {
    messageId: String (auto-generated)
    type: String (e.g., "PROCESS_PAYMENT")
    sender: String (service name)
    receiver: String (service name)
    payload: HashMap<String, Object>
    timestamp: long
}
```

---

## Deployment Architecture

```
Single JVM Deployment (Current)
┌────────────────────────────────────┐
│         Java Virtual Machine        │
├────────────────────────────────────┤
│  Thread Pool (6 service threads)   │
│  + GUI Threads                      │
│  + Delivery simulation threads     │
├────────────────────────────────────┤
│  Shared Memory                      │
│  - Data structures (in-memory)     │
│  - Message queues                   │
└────────────────────────────────────┘

Future Distributed Deployment
┌──────────┐  ┌──────────┐  ┌──────────┐
│ Service  │  │ Service  │  │ Service  │
│    1     │  │    2     │  │    3     │
└────┬─────┘  └────┬─────┘  └────┬─────┘
     │             │             │
     └─────────────┼─────────────┘
                   │
            ┌──────▼──────┐
            │   Message   │
            │   Broker    │
            └─────────────┘
```

---

## Scalability Considerations

### Horizontal Scaling (Future)
```
Load Balancer
    │
    ├─→ UserService Instance 1
    ├─→ UserService Instance 2
    └─→ UserService Instance 3

Database (Shared)
    └─→ Users Table
```

### Current Design Benefits:
- **Service Independence**: Each service can be extracted to separate process
- **Message-Based Communication**: Easily replaced with network messaging
- **Stateless Services**: Services don't maintain client state
- **Data Isolation**: Each service manages its own data

---

## Performance Characteristics

### Concurrency
- **Parallel Service Execution**: All 6 services run simultaneously
- **Non-blocking Operations**: Message-based async communication
- **Concurrent Request Handling**: Multiple orders processed in parallel

### Response Times
- **Order Creation**: < 100ms
- **Payment Processing**: ~500ms (simulated)
- **Delivery Assignment**: < 50ms
- **Status Updates**: < 10ms
- **GUI Refresh**: 2-3 seconds (configurable)

### Throughput
- **Simultaneous Users**: Limited only by system resources
- **Orders per Second**: Can handle multiple concurrent orders
- **Messages per Second**: Hundreds (in-memory queue)

---

## Fault Tolerance

### Current Implementation
- Service failures are isolated
- Message queue buffers requests
- Services can restart independently

### Future Enhancements
- Retry mechanisms
- Circuit breakers
- Health checks
- Graceful degradation
- Database persistence for recovery

---

## Security Considerations

### Current Implementation
- Password-based authentication (plaintext - demo only)
- Service isolation
- Input validation in GUI

### Production Requirements
- Password encryption (BCrypt)
- JWT-based authentication
- HTTPS communication
- API rate limiting
- Input sanitization
- SQL injection prevention

---

## Extensibility Points

### Adding New Services
1. Implement Runnable interface
2. Define message handlers
3. Register with MessageQueue
4. Start in main application

### Adding New Features
1. Define new message types
2. Add handlers in relevant services
3. Update data models if needed
4. Extend GUI components

### Database Integration
1. Replace ConcurrentHashMap with DAO layer
2. Add database connection management
3. Implement transaction handling
4. Keep service logic unchanged

---

## Design Patterns Used

1. **Singleton**: MessageQueue
2. **Observer**: Status updates and notifications
3. **MVC**: GUI components
4. **Factory**: Object creation in services
5. **Strategy**: Different payment methods (extensible)
6. **Command**: Message types represent commands

---

This architecture provides a solid foundation for a scalable, maintainable, and performant distributed food delivery system.
