#!/bin/bash
# compile_and_run.sh

echo "Building Project..."
# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all source files into the bin directory
javac src/ui/MainDashboard.java src/ui/SplashScreen.java src/logic/*.java src/models/*.java -d bin

if [ $? -eq 0 ]; then
    echo "Build Successful! Launching Application..."
    echo "----------------------------------------"
    # Run the application using the correct classpath
    java -cp bin src.ui.MainDashboard
else
    echo "Build Failed. Please check the errors above."
fi
