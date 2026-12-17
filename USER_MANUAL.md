# USER MANUAL
## Distributed Online Food Delivery System

---

## Table of Contents
1. [Getting Started](#getting-started)
2. [Customer Portal Guide](#customer-portal-guide)
3. [Admin Dashboard Guide](#admin-dashboard-guide)
4. [Troubleshooting](#troubleshooting)
5. [FAQs](#faqs)

---

## Getting Started

### System Requirements
- Java JDK 8 or higher
- Terminal/Command Prompt
- Minimum 2GB RAM
- Display resolution: 1024x768 or higher

### Installation Steps

1. **Extract the project files** to a directory of your choice
   ```
   cd /path/to/FoodDeliverySystem
   ```

2. **Compile the project**
   ```bash
   ./compile.sh
   ```
   
   You should see:
   ```
   =========================================
     Compiling Food Delivery System
   =========================================
   
   ✅ Compilation successful!
   Run './run.sh' to start the application
   ```

3. **Start the Server** (Step 1)
   ```bash
   ./run_server.sh
   ```
   
   The console will show:
   ```
   =========================================
     Starting Food Delivery Server
   =========================================
   ...
   ✅ Server ready on port 1099
   ✅ Server IP Address: 192.168.1.50
   Use this IP to connect from other clients: ./run_client.sh 192.168.1.50
   ```

   > **Tip**: The server script will try to automatically detect and display your IP address. If it shows `localhost`, make sure you are connected to a network.

4. **Start the Client** (Step 2)
   Open a **new** terminal window and run:
   ```bash
   ./run_client.sh
   ```
   
   Or to connect to a remote server:
   ```bash
   ./run_client.sh <SERVER_IP_ADDRESS>
   ```
   
   The console will show:
   ```
   =========================================
     Starting Food Delivery Client
   =========================================
   Connecting to server at localhost...
   ✅ Connected to server!
   ```

4. **Choose your interface**
   
   A launcher window will appear with two options:
   - 🛒 Customer Portal
   - 👨‍💼 Admin Dashboard

---

## Customer Portal Guide

### 1. Login

**Screen**: Login page with Food Delivery branding

**Pre-configured Accounts:**
- **Email**: rahul@email.com | **Password**: password123
- **Email**: priya@email.com | **Password**: password123
- **Email**: amit@email.com | **Password**: password123

**Steps:**
1. Enter email address
2. Enter password
3. Click "Login" button

**Initial Balance**: All users start with ₹1000 in their wallet

---

### 2. Browse Restaurants

**Screen**: Restaurant listing page

**Features:**
- View all available restaurants
- See cuisine types
- Check ratings (⭐)
- See wallet balance (top-right corner)

**Available Restaurants:**
1. **Spice Garden** - Indian cuisine (4.5⭐)
2. **Dragon Wok** - Chinese cuisine (4.3⭐)
3. **Pizza Palace** - Italian cuisine (4.7⭐)
4. **Dosa Corner** - South Indian cuisine (4.4⭐)

**Actions:**
- Click "View Menu" to see restaurant's offerings
- Click "My Orders" to view order history

---

### 3. View Menu

**Screen**: Restaurant menu with item listings

**Features:**
- Restaurant name displayed at top
- Menu items with descriptions
- Price for each item
- Veg 🟢 / Non-veg 🔴 indicators
- Cart counter showing number of items

**Item Information:**
- Name
- Description
- Price (in ₹)
- Category
- Dietary indicator

**Actions:**
- Click "Add to Cart" to add items
- Click cart icon to view cart
- Click "← Back" to return to restaurant list

**Example Items:**
- Butter Chicken - ₹280 🔴
- Paneer Tikka - ₹220 🟢
- Hakka Noodles - ₹160 🟢
- Margherita Pizza - ₹250 🟢

---

### 4. Shopping Cart

**Screen**: Cart summary with all selected items

**Display:**
- List of selected items
- Quantity for each item
- Individual prices
- Total amount

**Actions:**
1. Review your order
2. Check total amount
3. Click "Place Order" to proceed
4. Click "← Back" to add more items

**Order Validation:**
- System checks wallet balance
- If insufficient funds: Error message displayed
- If sufficient: Order is placed

---

### 5. Order Confirmation

**After placing order:**
1. Confirmation dialog appears
2. Order ID is displayed
3. Automatically navigated to "My Orders"

**Behind the scenes:**
- Payment is processed
- Delivery person is assigned
- Notifications are sent
- Order tracking begins

---

### 6. Track Orders

**Screen**: Order history and tracking

**Order Information:**
- Order ID (unique identifier)
- Restaurant name
- Total amount paid
- Current status

**Order Statuses:**
- 🟡 **PENDING** - Order received
- 🔵 **CONFIRMED** - Payment successful
- 🟣 **PREPARING** - Restaurant preparing food
- 🟠 **PICKED_UP** - Delivery person has your order
- 🟢 **DELIVERED** - Order completed
- 🔴 **CANCELLED** - Order cancelled

**Auto-Refresh:**
- Screen updates every 2 seconds
- No need to manually refresh
- Watch status change in real-time

**Typical Timeline:**
- Place order → Confirmed (1 second)
- Confirmed → Preparing (2 seconds)
- Preparing → Picked Up (5 seconds)
- Picked Up → Delivered (10 seconds)

---

### 7. Wallet Management

**Location**: Top-right corner of restaurant page

**Display Format**: 💰 Wallet: ₹XXX.XX

**How it works:**
- Automatically deducted when order is placed
- Updates in real-time
- Can be viewed at any time

**Initial Balance**: ₹1000.00

---

## Admin Dashboard Guide

### 1. Overview Tab

**Purpose**: Quick system statistics

**Metrics Displayed:**

1. **Total Users** (Blue card)
   - Shows number of registered users
   - Updates automatically

2. **Total Orders** (Green card)
   - Shows all orders ever placed
   - Includes all statuses

3. **Restaurants** (Orange card)
   - Number of restaurants in system
   - Currently: 4 restaurants

4. **Active Orders** (Purple card)
   - Orders currently being processed
   - Excludes delivered/cancelled

5. **Total Revenue** (Teal card)
   - Sum of all successful payments
   - In Indian Rupees (₹)

6. **Available Delivery** (Red card)
   - Delivery personnel ready to deliver
   - Currently free agents

**Refresh Rate**: Updates every 3 seconds

---

### 2. Orders Tab

**Purpose**: Monitor all orders in the system

**Columns:**
- **Order ID**: Unique identifier (ORD-timestamp)
- **User**: Customer name who placed order
- **Restaurant**: Restaurant name
- **Amount**: Total order value in ₹
- **Status**: Current order status
- **Payment ID**: Associated payment reference

**Features:**
- Scrollable table
- Non-editable (view only)
- Real-time updates
- Sorted by most recent

**Use Cases:**
- Check order details
- Monitor order flow
- Verify payments
- Track completion rate

---

### 3. Users Tab

**Purpose**: View all registered users

**Columns:**
- **User ID**: Unique user identifier
- **Name**: Full name
- **Email**: Email address
- **Phone**: Contact number
- **Wallet Balance**: Current wallet amount

**Features:**
- Complete user list
- Contact information
- Financial status
- Real-time balance updates

**Sample Data:**
- Rahul Kumar - rahul@email.com
- Priya Sharma - priya@email.com
- Amit Patel - amit@email.com

---

### 4. Restaurants Tab

**Purpose**: Manage restaurant listings

**Columns:**
- **Restaurant ID**: Unique identifier
- **Name**: Restaurant name
- **Cuisine**: Type of food
- **Rating**: Star rating
- **Menu Items**: Number of items available
- **Status**: Open/Closed

**Features:**
- Complete restaurant catalog
- Menu size visibility
- Quality indicators (ratings)

**Sample Restaurants:**
- Spice Garden (4 items)
- Dragon Wok (4 items)
- Pizza Palace (4 items)
- Dosa Corner (4 items)

---

### 5. Delivery Tab

**Purpose**: Monitor delivery personnel

**Columns:**
- **Delivery ID**: Unique identifier
- **Name**: Delivery person name
- **Phone**: Contact number
- **Vehicle**: Vehicle registration
- **Status**: AVAILABLE / BUSY / OFFLINE
- **Current Order**: Active delivery (if any)
- **Rating**: Performance rating

**Status Meanings:**
- **AVAILABLE**: Ready for new delivery
- **BUSY**: Currently delivering an order
- **OFFLINE**: Not available

**Features:**
- Real-time status tracking
- Assignment monitoring
- Performance metrics

**Sample Personnel:**
- Ravi Kumar (KA01AB1234)
- Suresh Reddy (KA01CD5678)
- Vijay Singh (KA01EF9012)
- And 2 more...

---

### 6. Payments Tab

**Purpose**: Financial transaction monitoring

**Columns:**
- **Payment ID**: Unique transaction ID
- **Order ID**: Associated order
- **User ID**: Customer who paid
- **Amount**: Transaction amount
- **Method**: Payment method used
- **Status**: SUCCESS / FAILED / PENDING
- **Transaction ID**: Bank/gateway reference

**Features:**
- Complete payment history
- Success/failure tracking
- Financial audit trail

**Payment Methods:**
- WALLET (currently implemented)
- CREDIT_CARD (future)
- DEBIT_CARD (future)
- UPI (future)
- CASH (future)

---

## Troubleshooting

### Problem: Compilation Fails

**Error**: "javac: command not found"

**Solution:**
1. Install Java JDK
2. Set JAVA_HOME environment variable
3. Add Java bin to PATH

**Error**: "cannot find symbol" errors

**Solution:**
1. Delete bin directory
2. Run compile.sh again
3. Ensure all .java files are present

---

### Problem: Application Won't Start

**Error**: Window doesn't appear

**Solution:**
1. Check if services started in console
2. Look for error messages
3. Ensure display is available (X11)
4. Try running with: `export DISPLAY=:0`

**Error**: "Exception in thread" messages

**Solution:**
1. Restart the application
2. Check available memory
3. Close other applications

---

### Problem: Login Fails

**Error**: "Invalid credentials"

**Solution:**
1. Use correct email format
2. Check password (case-sensitive)
3. Use pre-configured credentials:
   - rahul@email.com / password123
   - priya@email.com / password123
   - amit@email.com / password123

---

### Problem: Can't Place Order

**Error**: "Insufficient wallet balance"

**Solution:**
- Check wallet balance (top-right)
- Order total must be ≤ wallet balance
- Each user starts with ₹1000
- Try smaller orders

**Error**: "Cart is empty"

**Solution:**
- Add items to cart first
- Click "Add to Cart" on menu items
- Check cart counter is > 0

---

### Problem: Orders Not Updating

**Symptom**: Status remains same

**Solution:**
1. Wait a few seconds (auto-refresh)
2. Close and reopen orders page
3. Check console for service errors
4. Restart application if needed

---

## FAQs

### Q1: How many users can use the system simultaneously?
**A**: The system supports multiple concurrent users. Each user can have their own window and place orders in parallel.

### Q2: How long does delivery take?
**A**: In the simulation:
- Payment: ~1 second
- Preparation: ~5 seconds
- Delivery: ~10 seconds
- Total: ~16 seconds from order to delivery

### Q3: Can I add more restaurants or items?
**A**: Yes! Edit the `RestaurantService.java` file in the `initializeSampleRestaurants()` method to add more restaurants and menu items.

### Q4: How do I add more money to wallet?
**A**: Currently, wallets start with ₹1000. To add more, you can modify the User model or add a recharge feature in UserService.

### Q5: Can I use real payment methods?
**A**: Current version uses wallet-based payment simulation. Real payment gateways can be integrated in future versions.

### Q6: How do I reset the system?
**A**: Simply close the application and run it again. All data is in-memory and resets on restart.

### Q7: Can I view order details?
**A**: Yes, in the Admin Dashboard → Orders tab, you can see all order information including items, amounts, and status.

### Q8: What happens if no delivery person is available?
**A**: The system will log a warning. In future versions, orders can be queued until delivery person becomes available.

### Q9: Can I cancel an order?
**A**: Currently, cancellation happens automatically if payment fails. Manual cancellation feature can be added in future versions.

### Q10: How do I see notifications?
**A**: Notifications are currently logged in the console. A notification panel in the GUI can be added for better visibility.

---

## Tips for Best Experience

### For Customers:
1. Start with small orders to understand the flow
2. Watch the console to see service communication
3. Try placing multiple orders to see parallel processing
4. Check wallet balance before ordering
5. Use the order history to track deliveries

### For Admins:
1. Keep dashboard open while customers order
2. Watch statistics update in real-time
3. Monitor each tab to understand system state
4. Check delivery personnel availability
5. Use payment tab for financial oversight

### For Demonstrations:
1. Open both Customer Portal and Admin Dashboard
2. Place order in Customer Portal
3. Watch it appear and progress in Admin Dashboard
4. Show console to see distributed service communication
5. Open multiple customer windows for concurrent orders

---

## Getting Help

### Console Logs
- Monitor the terminal for service messages
- Look for emojis indicating actions:
  - 🚀 Service started
  - ✅ Success
  - ❌ Error
  - 📬 Message sent
  - 📭 Message received
  - 💳 Payment
  - 🚴 Delivery
  - 🔔 Notification

### Debug Mode
- All service communications are logged
- Check console for message flow
- Timestamps help track processing time

---

## System Shutdown

To properly close the application:

1. Close all GUI windows
2. Press Ctrl+C in terminal
3. Services will stop gracefully

**Note**: All data is lost on shutdown (in-memory storage)

---

## Credits

**Developed for**: Distributed Computing Course  
**Architecture**: Microservices with Message Passing  
**Technology**: Java with Swing GUI  
**Purpose**: Educational demonstration of distributed systems

---

**For technical issues or questions, refer to the PROJECT_REPORT.md and README.md files.**
