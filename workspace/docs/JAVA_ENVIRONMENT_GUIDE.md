# Java Development Environment Guide

## Overview
This is your dedicated Java development environment, completely separate from Python.

## Directory Structure
```
workspace/
├── src/           # Java source files (.java)
├── bin/           # Compiled bytecode (.class)
├── lib/           # External JAR libraries
├── docs/          # Documentation
├── build.bat      # Compile all Java files
├── run.bat        # Run Java programs
├── clean.bat      # Clean compiled files
└── create-project.bat # Generate new projects
```

## Quick Start

### 1. Activate Java Environment
```cmd
# From main JAVA directory
java-env.bat
```

### 2. Create a New Project
```cmd
create-project.bat MyProject
```

### 3. Compile and Run
```cmd
# Compile all files
build.bat

# Run specific class
run.bat ClassName
```

## Available Commands

### In Java Environment Shell:
- `jcompile file.java` - Compile single file
- `jrun ClassName` - Run compiled class
- `jbuild` - Build all files in src/
- `jclean` - Clean compiled files
- `jsrc` - Navigate to src directory
- `jbin` - Navigate to bin directory
- `jworkspace` - Navigate to workspace root

### Batch Scripts:
- `build.bat` - Compile all Java files in src/
- `run.bat ClassName` - Run a compiled Java class
- `clean.bat` - Remove all .class files
- `create-project.bat ProjectName` - Create new project structure

## Environment Variables
- `JAVA_WORKSPACE` - Points to workspace directory
- `JAVA_SRC` - Points to src directory
- `JAVA_BIN` - Points to bin directory
- `JAVA_LIB` - Points to lib directory
- `CLASSPATH` - Set to include bin and lib directories

## Best Practices

### Project Organization
1. Put all `.java` files in `src/` or `src/ProjectName/`
2. Compiled `.class` files go automatically to `bin/`
3. External libraries go in `lib/`
4. Documentation goes in `docs/`

### Development Workflow
1. Write Java code in `src/`
2. Run `build.bat` to compile
3. Run `run.bat ClassName` to execute
4. Use `clean.bat` to clean up when needed

### Package Structure
For packages, create subdirectories in `src/`:
```
src/
├── com/
│   └── mycompany/
│       └── myproject/
│           └── MyClass.java
```

Compile with: `javac -d bin src/com/mycompany/myproject/*.java`
Run with: `java -cp bin com.mycompany.myproject.MyClass`

## Troubleshooting

### Common Issues
1. **ClassNotFoundException**: Make sure the class is compiled and in the bin directory
2. **Package errors**: Ensure directory structure matches package declarations
3. **Classpath issues**: Use the provided scripts which set classpath automatically

### Environment Conflicts
This environment is designed to be separate from Python. If you see Python-related messages:
1. Close current terminal
2. Open new terminal
3. Run `java-env.bat` to start clean Java environment

## Adding External Libraries
1. Download JAR files
2. Place them in `lib/` directory
3. They'll be automatically included in classpath by build scripts

## IDE Integration
This environment works with any Java IDE:
- **VS Code**: Open the workspace folder
- **IntelliJ IDEA**: Import as existing project
- **Eclipse**: Import as existing Java project
- **NetBeans**: Open as NetBeans project

Set the source folder to `src/` and output folder to `bin/` in your IDE settings.