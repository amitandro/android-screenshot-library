#!/bin/bash

# Screenshot Library - Quick Setup Script
# This script helps you quickly set up the development environment

set -e

echo "=========================================="
echo "Screenshot Library - Setup Script"
echo "=========================================="
echo ""

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to print colored messages
print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

print_error() {
    echo -e "${RED}✗ $1${NC}"
}

print_warning() {
    echo -e "${YELLOW}⚠ $1${NC}"
}

print_info() {
    echo -e "ℹ $1"
}

# Check if command exists
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

# Check Java
echo "Checking Java installation..."
if command_exists java; then
    JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
    if [ "$JAVA_VERSION" -ge "17" ]; then
        print_success "Java 17+ is installed"
    else
        print_error "Java 17 or higher is required (found Java $JAVA_VERSION)"
        exit 1
    fi
else
    print_error "Java is not installed"
    exit 1
fi

# Check Maven
echo "Checking Maven installation..."
if command_exists mvn; then
    print_success "Maven is installed"
else
    print_warning "Maven is not installed (required for backend)"
fi

# Check Docker
echo "Checking Docker installation..."
if command_exists docker; then
    print_success "Docker is installed"
else
    print_warning "Docker is not installed (optional)"
fi

# Check Git
echo "Checking Git installation..."
if command_exists git; then
    print_success "Git is installed"
else
    print_warning "Git is not installed (recommended)"
fi

echo ""
echo "=========================================="
echo "Setup Options"
echo "=========================================="
echo ""
echo "1. Set up Backend only"
echo "2. Set up with Docker Compose"
echo "3. Check prerequisites only"
echo "4. Exit"
echo ""
read -p "Choose an option (1-4): " choice

case $choice in
    1)
        echo ""
        print_info "Setting up Backend..."
        cd backend
        
        print_info "Installing dependencies..."
        mvn clean install
        
        print_success "Backend setup complete!"
        echo ""
        print_info "To start the backend, run:"
        echo "  cd backend"
        echo "  mvn spring-boot:run"
        echo ""
        print_info "Backend will be available at: http://localhost:8080"
        print_info "Swagger UI: http://localhost:8080/swagger-ui.html"
        ;;
        
    2)
        echo ""
        if ! command_exists docker; then
            print_error "Docker is not installed. Please install Docker first."
            exit 1
        fi
        
        print_info "Starting services with Docker Compose..."
        docker-compose up -d
        
        print_success "Services started successfully!"
        echo ""
        print_info "Backend API: http://localhost:8080"
        print_info "Swagger UI: http://localhost:8080/swagger-ui.html"
        print_info "PostgreSQL: localhost:5432"
        print_info "PgAdmin: http://localhost:5050"
        echo ""
        print_info "To view logs: docker-compose logs -f"
        print_info "To stop services: docker-compose down"
        ;;
        
    3)
        echo ""
        print_info "Prerequisites check complete!"
        echo ""
        print_info "For Android development:"
        echo "  - Install Android Studio"
        echo "  - Install Android SDK (API 34)"
        echo "  - Set ANDROID_HOME environment variable"
        echo ""
        print_info "For iOS development (macOS only):"
        echo "  - Install Xcode 14+"
        echo "  - Install CocoaPods: sudo gem install cocoapods"
        echo ""
        print_info "For Backend development:"
        echo "  - JDK 17+ ✓"
        echo "  - Maven 3.8+ (install if needed)"
        ;;
        
    4)
        echo "Exiting..."
        exit 0
        ;;
        
    *)
        print_error "Invalid option"
        exit 1
        ;;
esac

echo ""
echo "=========================================="
print_success "Setup Complete!"
echo "=========================================="
echo ""
print_info "Next steps:"
echo "  1. Read the documentation in docs/"
echo "  2. Check PROJECT_SUMMARY.md for an overview"
echo "  3. Follow docs/SETUP_GUIDE.md for detailed instructions"
echo ""
