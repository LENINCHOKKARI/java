#!/bin/bash

# Java Learning Hub - Master Script (Linux/macOS)
# Interactive menu system for Java development

echo "========================================"
echo "      Java Learning Hub Master Script"
echo "========================================"
echo ""

# Colors for better output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to check if Java is installed
check_java() {
    if ! command -v java &> /dev/null; then
        echo -e "${RED}Java is not installed or not in PATH${NC}"
        echo "Please install Java and try again"
        exit 1
    fi
    
    if ! command -v javac &> /dev/null; then
        echo -e "${RED}Java compiler (javac) is not installed or not in PATH${NC}"
        echo "Please install JDK and try again"
        exit 1
    fi
    
    echo -e "${GREEN}Java environment OK${NC}"
    java -version
    echo ""
}

# Function to compile all Java files
compile_all() {
    echo -e "${BLUE}Compiling all Java files...${NC}"
    
    # Create build directory
    mkdir -p build
    
    # Find and compile all Java files
    find src -name "*.java" -exec javac -cp ".:lib/*" -d build {} + 2>&1
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}Compilation successful!${NC}"
    else
        echo -e "${RED}Compilation failed. Please check errors above.${NC}"
    fi
}

# Function to run examples from a specific directory
run_examples() {
    local dir=$1
    echo -e "${BLUE}Running examples from $dir...${NC}"
    
    if [ ! -d "src/$dir" ]; then
        echo -e "${RED}Directory src/$dir not found${NC}"
        return 1
    fi
    
    # Compile first
    javac -cp ".:lib/*" src/$dir/*.java
    
    # Run each class that has a main method
    for file in src/$dir/*.java; do
        if grep -q "public static void main" "$file"; then
            classname=$(basename "$file" .java)
            echo -e "${YELLOW}Running $classname...${NC}"
            cd src/$dir
            java -cp ".:../../lib/*" "$classname"
            cd ../..
            echo ""
        fi
    done
}

# Function to generate documentation
generate_docs() {
    echo -e "${BLUE}Generating documentation...${NC}"
    
    mkdir -p docs/api
    
    find src -name "*.java" | xargs javadoc -d docs/api -cp ".:lib/*" \
        -windowtitle "Java Learning Hub API" \
        -doctitle "Java Learning Hub API Documentation" \
        -header "<b>Java Learning Hub</b>"
    
    echo -e "${GREEN}Documentation generated in docs/api/${NC}"
}

# Function to run health check
health_check() {
    echo -e "${BLUE}Running health check...${NC}"
    
    # Check Java installation
    check_java
    
    # Check directory structure
    echo "Checking directory structure..."
    for dir in src/basics src/oop src/intermediate src/advanced projects scripts docs; do
        if [ -d "$dir" ]; then
            echo -e "${GREEN}✓${NC} $dir exists"
        else
            echo -e "${RED}✗${NC} $dir missing"
        fi
    done
    
    # Check for README files
    echo ""
    echo "Checking documentation..."
    for readme in README.md CONTRIBUTING.md LICENSE; do
        if [ -f "$readme" ]; then
            echo -e "${GREEN}✓${NC} $readme exists"
        else
            echo -e "${RED}✗${NC} $readme missing"
        fi
    done
    
    # Try compiling a simple example
    echo ""
    echo "Testing compilation..."
    if [ -f "src/basics/HelloWorld.java" ]; then
        javac src/basics/HelloWorld.java
        if [ $? -eq 0 ]; then
            echo -e "${GREEN}✓${NC} Compilation test passed"
            rm -f src/basics/HelloWorld.class
        else
            echo -e "${RED}✗${NC} Compilation test failed"
        fi
    fi
    
    echo -e "${GREEN}Health check completed!${NC}"
}

# Main menu
show_menu() {
    echo "Choose an option:"
    echo "1. Compile all Java files"
    echo "2. Run basics examples"
    echo "3. Run OOP examples"
    echo "4. Run intermediate examples"
    echo "5. Run advanced examples"
    echo "6. Run projects"
    echo "7. Open workspace"
    echo "8. Generate documentation"
    echo "9. Health check"
    echo "0. Exit"
    echo ""
}

# Main script execution
main() {
    # Check Java installation first
    check_java
    
    while true; do
        show_menu
        read -p "Enter your choice (0-9): " choice
        
        case $choice in
            1)
                compile_all
                ;;
            2)
                run_examples "basics"
                ;;
            3)
                run_examples "oop"
                ;;
            4)
                run_examples "intermediate"
                ;;
            5)
                run_examples "advanced"
                ;;
            6)
                echo -e "${BLUE}Available projects:${NC}"
                ls -la projects/
                echo ""
                echo "To run a project, navigate to its directory and follow the README"
                ;;
            7)
                echo -e "${BLUE}Opening workspace directory...${NC}"
                if command -v code &> /dev/null; then
                    code workspace/
                elif command -v open &> /dev/null; then
                    open workspace/
                else
                    echo "Please navigate to the workspace/ directory manually"
                fi
                ;;
            8)
                generate_docs
                ;;
            9)
                health_check
                ;;
            0)
                echo -e "${GREEN}Happy coding! 🚀${NC}"
                exit 0
                ;;
            *)
                echo -e "${RED}Invalid option. Please choose 0-9.${NC}"
                ;;
        esac
        
        echo ""
        read -p "Press Enter to continue..."
        echo ""
    done
}

# Run the main function
main