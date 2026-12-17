#!/bin/bash

echo "========================================="
echo "  Starting Food Delivery Client"
echo "========================================="

# Check if compiled classes exist
if [ ! -d "bin" ]; then
    echo "❌ Error: 'bin' directory not found. Run './compile.sh' first."
    exit 1
fi

# Run the client
# Connect to localhost by default, or pass argument
HOST=${1:-localhost}
java -cp bin FoodDeliveryClient $HOST
