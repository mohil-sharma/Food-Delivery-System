#!/bin/bash

echo "========================================="
echo "  Starting Ngrok Tunnel for Food Delivery"
echo "========================================="

# Port used for RMI Registry and all Services
PORT=1099

# Check if ngrok is installed
if ! command -v ngrok &> /dev/null; then
    echo "❌ Error: ngrok is not installed."
    echo "Please install it from https://ngrok.com/download"
    exit 1
fi

echo "🚀 Starting TCP tunnel on port $PORT..."
echo "Press Ctrl+C to stop."
echo ""

# Start ngrok and capture the output to get the public URL
# We run it in the background if we want to extract the URL, 
# but for a simple script, it's better to run it in the foreground 
# so the user sees the ngrok dashboard.
ngrok tcp $PORT
