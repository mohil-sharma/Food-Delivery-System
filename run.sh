#!/bin/bash

echo "========================================="
echo "  Starting Food Delivery System"
echo "========================================="

# Run the application
cd bin
java FoodDeliverySystem

if [ $? -ne 0 ]; then
    echo ""
    echo "❌ Execution failed!"
    echo "Please make sure you've compiled the project first using './compile.sh'"
    exit 1
fi
