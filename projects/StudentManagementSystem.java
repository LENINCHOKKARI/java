import java.util.*;
import java.util.stream.Collectors;

class Student {
    private int id;
    private String name;
    private int age;
    private String course;
    private double grade;
    
    public Student(int id, String name, int age, String course, double grade) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.grade = grade;
    }
    
    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }
    public double getGrade() { return grade; }
    
    // Setters
    public void setGrade(double grade) { this.grade = grade; }
    
    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Age: %d, Course: %s, Grade: %.2f", 
                           id, name, age, course, grade);
    }
}

class StudentManager {
    private List<Student> students;
    
    public StudentManager() {
        this.students = new ArrayList<>();
    }
    
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }
    
    public void removeStudent(int id) {
        students.removeIf(student -> student.getId() == id);
        System.out.println("Student removed successfully!");
    }
    
    public Student findStudentById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(student -> student.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        System.out.println("\n=== All Students ===");
        students.forEach(System.out::println);
    }
    
    public void displayStudentsByCourse(String course) {
        List<Student> courseStudents = students.stream()
                .filter(student -> student.getCourse().equalsIgnoreCase(course))
                .collect(Collectors.toList());
        
        if (courseStudents.isEmpty()) {
            System.out.println("No students found for course: " + course);
            return;
        }
        
        System.out.println("\n=== Students in " + course + " ===");
        courseStudents.forEach(System.out::println);
    }
    
    public void displayTopStudents(int count) {
        List<Student> topStudents = students.stream()
                .sorted((s1, s2) -> Double.compare(s2.getGrade(), s1.getGrade()))
                .limit(count)
                .collect(Collectors.toList());
        
        System.out.println("\n=== Top " + count + " Students ===");
        topStudents.forEach(System.out::println);
    }
    
    public double getAverageGrade() {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }
    
    public Map<String, Long> getStudentCountByCourse() {
        return students.stream()
                .collect(Collectors.groupingBy(Student::getCourse, Collectors.counting()));
    }
}

public class StudentManagementSystem {
    private static StudentManager manager = new StudentManager();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Add sample data
        addSampleData();
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    removeStudent();
                    break;
                case 3:
                    findStudent();
                    break;
                case 4:
                    manager.displayAllStudents();
                    break;
                case 5:
                    displayByCourse();
                    break;
                case 6:
                    displayTopStudents();
                    break;
                case 7:
                    displayStatistics();
                    break;
                case 8:
                    System.out.println("Thank you for using Student Management System!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. Remove Student");
        System.out.println("3. Find Student");
        System.out.println("4. Display All Students");
        System.out.println("5. Display Students by Course");
        System.out.println("6. Display Top Students");
        System.out.println("7. Display Statistics");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void addStudent() {
        try {
            System.out.print("Enter student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter student age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter course: ");
            String course = scanner.nextLine();
            
            System.out.print("Enter grade (0-100 or A/B/C/D/F): ");
            String gradeInput = scanner.nextLine().trim();
            double grade = parseGrade(gradeInput);
            
            Student student = new Student(id, name, age, course, grade);
            manager.addStudent(student);
        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
            scanner.nextLine(); // Clear invalid input
        }
    }
    
    private static double parseGrade(String gradeInput) {
        // Try to parse as number first
        try {
            double numericGrade = Double.parseDouble(gradeInput);
            if (numericGrade >= 0 && numericGrade <= 100) {
                return numericGrade;
            } else {
                throw new IllegalArgumentException("Numeric grade must be between 0-100");
            }
        } catch (NumberFormatException e) {
            // Parse as letter grade
            switch (gradeInput.toUpperCase()) {
                case "A": return 90.0;
                case "B": return 80.0;
                case "C": return 70.0;
                case "D": return 60.0;
                case "F": return 50.0;
                default: throw new IllegalArgumentException("Invalid grade. Use 0-100 or A/B/C/D/F");
            }
        }
    }
    
    private static void removeStudent() {
        System.out.print("Enter student ID to remove: ");
        int id = scanner.nextInt();
        manager.removeStudent(id);
    }
    
    private static void findStudent() {
        System.out.print("Enter student ID to find: ");
        int id = scanner.nextInt();
        Student student = manager.findStudentById(id);
        
        if (student != null) {
            System.out.println("Student found: " + student);
        } else {
            System.out.println("Student not found.");
        }
    }
    
    private static void displayByCourse() {
        System.out.print("Enter course name: ");
        String course = scanner.nextLine();
        manager.displayStudentsByCourse(course);
    }
    
    private static void displayTopStudents() {
        System.out.print("Enter number of top students to display: ");
        int count = scanner.nextInt();
        manager.displayTopStudents(count);
    }
    
    private static void displayStatistics() {
        System.out.println("\n=== Statistics ===");
        System.out.printf("Average Grade: %.2f%n", manager.getAverageGrade());
        
        Map<String, Long> courseCounts = manager.getStudentCountByCourse();
        System.out.println("Students by Course:");
        courseCounts.forEach((course, count) -> 
            System.out.println("  " + course + ": " + count + " students"));
    }
    
    private static void addSampleData() {
        manager.addStudent(new Student(1, "Alice Johnson", 20, "Computer Science", 85.5));
        manager.addStudent(new Student(2, "Bob Smith", 22, "Mathematics", 92.0));
        manager.addStudent(new Student(3, "Charlie Brown", 21, "Physics", 78.5));
        manager.addStudent(new Student(4, "Diana Prince", 19, "Computer Science", 88.0));
        manager.addStudent(new Student(5, "Eve Wilson", 23, "Mathematics", 95.5));
    }
}