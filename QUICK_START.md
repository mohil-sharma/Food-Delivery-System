# QUICK START GUIDE
## Distributed Online Food Delivery System

---

## ⚡ 5-Minute Setup

### Step 1: Compile (30 seconds)
```bash
cd FoodDeliverySystem
./compile.sh
```

### Step 2: Run (5 seconds)
```bash
./run.sh
```

### Step 3: Use the System
1. **Launcher appears** → Choose "Customer Portal" or "Admin Dashboard"
2. **Login** (Customer Portal):
   - Email: `rahul@email.com`
   - Password: `password123`
3. **Order Food**:
   - Click any restaurant → "View Menu"
   - Add items → Click cart → "Place Order"
4. **Watch Magic Happen**:
   - Order processes automatically
   - Delivery person assigned
   - Status updates in real-time
   - Watch console for service communication!

---

## 🎯 Project Highlights

### ✅ What You'll See

**6 Microservices Running in Parallel:**
1. UserService - Authentication & wallet
2. RestaurantService - Restaurants & menus
3. OrderService - Order management
4. PaymentService - Payment processing
5. DeliveryService - Delivery assignment
6. NotificationService - User alerts

**Message-Based Communication:**
- Services send messages asynchronously
- Message queue manages communication
- No direct service dependencies
- Console shows all message passing!

**Professional GUIs:**
- Customer Portal: Browse, order, track
- Admin Dashboard: Monitor everything

---

## 📊 Demo Flow (16 seconds)

1. **[0s]** Login → Browse → Add to cart → Place order
2. **[1s]** Payment processing → Success!
3. **[2s]** Order confirmed → Delivery assigned
4. **[7s]** Food preparation → Order picked up
5. **[17s]** Order delivered! → Status: DELIVERED ✅

Watch the console to see services communicating!

---

## 🏗️ Architecture in 3 Lines

```
Customer GUI → Services (running in parallel)
                    ↕
            Message Queue
                    ↕
Services communicate asynchronously
```

---

## 📁 Project Structure

```
FoodDeliverySystem/
├── common/              # Shared models & message queue
├── services/            # 6 microservices
├── gui/                 # Customer & Admin interfaces
├── FoodDeliverySystem.java  # Main application
├── *.sh                 # Build & run scripts
└── *.md                 # Documentation
```

**Total Files:**
- 18 Java source files
- 1100+ lines of code
- Complete distributed system!

---

## 🎓 Learning Points

This project demonstrates:

✅ **Distributed Computing**
- Microservices architecture
- Independent services
- Parallel processing

✅ **Inter-Service Communication**
- Message passing
- Asynchronous communication
- Event-driven design

✅ **Concurrency**
- Multi-threading
- Thread-safe data structures
- Concurrent request handling

✅ **Real-World Application**
- Complete order flow
- Payment processing
- Delivery management
- User notifications

---

## 🎨 Screenshots Worth Noting

When you run the system, you'll see:

1. **Console Output**: 
   - 🚀 Services starting
   - 📬📭 Messages being sent/received
   - 💳 Payments processing
   - 🚴 Deliveries assigned
   - ✅ Orders delivered

2. **Customer Portal**:
   - Modern orange/white theme
   - Intuitive navigation
   - Real-time updates
   - Shopping cart

3. **Admin Dashboard**:
   - 6 color-coded tabs
   - Live statistics
   - Complete system view
   - Auto-refreshing tables

---

## 💡 Try This!

**Concurrent Orders Demo:**
1. Launch Customer Portal → Login
2. Launch another Customer Portal → Login as different user
3. Both place orders simultaneously
4. Watch Admin Dashboard update
5. See console show parallel processing!

**Message Passing Demo:**
1. Place an order
2. Watch console closely
3. See messages:
   ```
   📬 Message queued for PaymentService: PROCESS_PAYMENT
   📭 Message consumed by PaymentService: PROCESS_PAYMENT
   💳 Payment successful
   📬 Message queued for OrderService: PAYMENT_SUCCESS
   📬 Message queued for DeliveryService: ASSIGN_DELIVERY
   🚴 Delivery person assigned
   ```

---

## 🔧 Customization

Want to modify? Easy!

**Add Restaurants:**
→ Edit `services/RestaurantService.java` → `initializeSampleRestaurants()`

**Add Users:**
→ Edit `services/UserService.java` → `initializeSampleUsers()`

**Change Wallet Balance:**
→ Edit `common/models/User.java` → constructor

**Add Delivery Persons:**
→ Edit `services/DeliveryService.java` → `initializeSampleDeliveryPersons()`

---

## 📚 Documentation Included

1. **README.md** - Complete project overview
2. **PROJECT_REPORT.md** - Detailed technical report (25+ pages)
3. **USER_MANUAL.md** - Step-by-step user guide
4. **QUICK_START.md** - This file!

---

## ✨ Features Checklist

Core Requirements:
- ✅ Distributed architecture
- ✅ Independent services
- ✅ Message-based communication
- ✅ Parallel processing
- ✅ Complete food delivery flow
- ✅ Professional GUIs

Bonus Features:
- ✅ Real-time updates
- ✅ Admin dashboard
- ✅ Wallet system
- ✅ Order tracking
- ✅ Notifications
- ✅ Multiple restaurants
- ✅ Auto delivery simulation

---

## 🎯 Project Objectives - ACHIEVED!

1. ✅ Design distributed online food delivery system
2. ✅ Implement core modules (6 services)
3. ✅ Enable service communication (Message Queue)
4. ✅ Handle multiple concurrent users/orders
5. ✅ Improve performance via parallel processing
6. ✅ Simulate Zomato/Swiggy at basic level

---

## 🚀 Ready to Impress?

This project shows:
- **Architecture**: Microservices + Message Passing
- **Scale**: Handles concurrent requests
- **UI/UX**: Professional interfaces
- **Real-world**: Complete business logic
- **Code Quality**: Clean, documented, extensible

Perfect for:
- Course projects ✅
- Portfolio showcase ✅
- Learning distributed systems ✅
- Understanding microservices ✅

---

## 📞 Need Help?

Check these files:
- **Can't compile?** → README.md "Installation & Setup"
- **Usage questions?** → USER_MANUAL.md
- **Technical details?** → PROJECT_REPORT.md
- **Code understanding?** → Comments in source files

---

## 🎉 Final Words

You now have a **complete, working, distributed food delivery system**!

- 18 Java files
- 6 microservices
- 2 GUIs
- Full documentation
- Ready to run!

**Just compile and enjoy! 🍕🚀**

---

Made with ❤️ for Distributed Computing Course
