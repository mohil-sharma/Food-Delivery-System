#!/bin/bash

echo "========================================="
echo "  Starting Food Delivery Server"
echo "========================================="

# Check if compiled classes exist
if [ ! -d "bin" ]; then
    echo "❌ Error: 'bin' directory not found. Run './compile.sh' first."
    exit 1
fi

# Get local IP address (macOS specific)
IP=$(ipconfig getifaddr en0 2>/dev/null)
if [ -z "$IP" ]; then
    IP=$(ipconfig getifaddr en1 2>/dev/null)
fi
if [ -z "$IP" ]; then
    IP="localhost"
fi

echo "✅ Server IP Address: $IP"
echo "Use this IP to connect from other clients: ./run_client.sh $IP"
echo ""

# Run the server
java -cp bin FoodDeliveryServer

