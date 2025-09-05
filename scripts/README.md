# Java Development Tools & Scripts

Automation scripts to streamline your Java development workflow.

## 🛠️ Available Tools

### Core Development Scripts
- **`JavaMaster.bat`** - Main menu system for all operations
- **`compile-all.bat`** - Compile all Java files in the project
- **`run-java.bat`** - Run specific Java classes with arguments
- **`run-examples.bat`** - Run examples from specific directories

### Project Management
- **`create-project.bat`** - Scaffold new Java projects
- **`backup-projects.bat`** - Create backups of all projects
- **`clean-all.bat`** - Remove all .class files and temp files

### Quality & Testing
- **`test-all.bat`** - Run all available tests
- **`quality-check.bat`** - Code quality analysis
- **`health-check.bat`** - System health verification

### Documentation & Setup
- **`generate-docs.bat`** - Generate JavaDoc documentation
- **`setup-java-env.bat`** - Configure Java development environment
- **`java-env.bat`** - Set Java environment variables

### Development Utilities
- **`watch-mode.bat`** - Auto-compile on file changes
- **`create-shortcuts.bat`** - Create desktop shortcuts
- **`QuickStart.bat`** - Quick project initialization

## 🚀 Quick Start

### Run the Master Menu
```bash
cd java-learning/scripts
JavaMaster.bat
```

### Compile Everything
```bash
scripts\compile-all.bat
```

### Run Specific Examples
```bash
scripts\run-examples.bat basics
scripts\run-examples.bat oop
scripts\run-examples.bat advanced
```

### Generate Documentation
```bash
scripts\generate-docs.bat
```

## 📋 Script Details

### JavaMaster.bat
Interactive menu system providing:
1. Compile all Java files
2. Run basics examples
3. Run OOP examples
4. Run intermediate examples
5. Run advanced examples
6. Run projects
7. Open workspace
8. Generate documentation
9. Health check

### compile-all.bat
- Recursively finds all .java files
- Compiles with proper classpath
- Reports compilation errors
- Creates necessary directories

### run-examples.bat
Usage: `run-examples.bat [directory]`
- Runs all runnable classes in specified directory
- Handles command-line arguments
- Provides execution reports

## 🔧 Customization

All scripts can be customized by editing the .bat files. Common modifications:
- Change Java compiler flags
- Modify classpath settings
- Add custom build steps
- Configure output directories

## 🐛 Troubleshooting

### Common Issues
- **Java not found**: Run `setup-java-env.bat`
- **Compilation errors**: Check `health-check.bat`
- **Path issues**: Verify JAVA_HOME is set

### Getting Help
- Run `health-check.bat` for system diagnostics
- Check individual script comments for usage
- Use `JavaMaster.bat` for guided operations