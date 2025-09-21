#!/bin/bash

# Grandpa's TV Channels App Build Script

echo "🎬 Building Grandpa's TV Channels App..."

# Clean previous build
echo "🧹 Cleaning previous build..."
./gradlew clean

# Build the app
echo "🔨 Building the app..."
./gradlew assembleDebug

# Check if build was successful
if [ $? -eq 0 ]; then
    echo "✅ Build successful!"
    echo "📱 APK location: app/build/outputs/apk/debug/app-debug.apk"
    echo ""
    echo "📋 Installation Instructions:"
    echo "1. Transfer the APK to your Android TV device"
    echo "2. Enable 'Unknown Sources' in Android TV settings"
    echo "3. Install the APK using a file manager"
    echo "4. Launch 'Grandpa's TV Channels' from the app drawer"
    echo ""
    echo "🎯 Features:"
    echo "- 50 pre-configured channels (1-50)"
    echo "- Traditional channel number input"
    echo "- YouTube video integration"
    echo "- Android TV optimized interface"
    echo "- Easy navigation with remote control"
else
    echo "❌ Build failed! Please check the errors above."
    exit 1
fi

