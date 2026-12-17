#!/bin/bash

echo "========================================="
echo "  Compiling Food Delivery System"
echo "========================================="

# Create bin directory
mkdir -p bin

# Compile all Java files
javac -d bin \
    common/*.java \
    common/models/*.java \
    services/*.java \
    gui/*.java \
    FoodDeliverySystem.java \
    FoodDeliveryServer.java \
    FoodDeliveryClient.java

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Compilation successful!"
    echo "Run './run.sh' to start the application"
else
    echo ""
    echo "❌ Compilation failed!"
    exit 1
fi
