import java.util.*;
import java.util.stream.Collectors;
import java.io.*;

/**
 * Core business logic - shared by both GUI and Web interfaces
 */
public class StudentManager {
    private List<Student> students;
    private int nextId;
    private final String dataFile = "students.txt";
    
    public StudentManager() {
        this.students = new ArrayList<>();
        this.nextId = 1;
        loadStudents();
    }
    
    // Add student
    public boolean addStudent(String name, int age, String course, double grade, String email) {
        try {
            Student student = new Student(nextId++, name, age, course, grade, email);
            students.add(student);
            saveStudents();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    // Get all students
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    // Find student by ID
    public Student findStudentById(int id) {
        return students.stream()
            .filter(s -> s.getId() == id)
            .findFirst()
            .orElse(null);
    }
    
    // Update student
    public boolean updateStudent(int id, String name, int age, String course, double grade, String email) {
        Student student = findStudentById(id);
        if (student != null) {
            student.setName(name);
            student.setAge(age);
            student.setCourse(course);
            student.setGrade(grade);
            student.setEmail(email);
            saveStudents();
            return true;
        }
        return false;
    }
    
    // Delete student
    public boolean deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            saveStudents();
        }
        return removed;
    }
    
    // Search students
    public List<Student> searchStudents(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return students.stream()
            .filter(s -> s.getName().toLowerCase().contains(lowerKeyword) ||
                        s.getCourse().toLowerCase().contains(lowerKeyword) ||
                        s.getEmail().toLowerCase().contains(lowerKeyword))
            .collect(Collectors.toList());
    }
    
    // Get students by course
    public List<Student> getStudentsByCourse(String course) {
        return students.stream()
            .filter(s -> s.getCourse().equalsIgnoreCase(course))
            .collect(Collectors.toList());
    }
    
    // Get statistics
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        if (students.isEmpty()) {
            stats.put("totalStudents", 0);
            stats.put("averageGrade", 0.0);
            stats.put("passingStudents", 0);
            stats.put("failingStudents", 0);
            return stats;
        }
        
        stats.put("totalStudents", students.size());
        stats.put("averageGrade", students.stream().mapToDouble(Student::getGrade).average().orElse(0.0));
        stats.put("passingStudents", students.stream().mapToInt(s -> s.getGrade() >= 60 ? 1 : 0).sum());
        stats.put("failingStudents", students.stream().mapToInt(s -> s.getGrade() < 60 ? 1 : 0).sum());
        
        // Course distribution
        Map<String, Long> courseDistribution = students.stream()
            .collect(Collectors.groupingBy(Student::getCourse, Collectors.counting()));
        stats.put("courseDistribution", courseDistribution);
        
        // Grade distribution
        Map<String, Long> gradeDistribution = students.stream()
            .collect(Collectors.groupingBy(Student::getLetterGrade, Collectors.counting()));
        stats.put("gradeDistribution", gradeDistribution);
        
        return stats;
    }
    
    // Get all unique courses
    public List<String> getAllCourses() {
        return students.stream()
            .map(Student::getCourse)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }
    
    // Data persistence
    private void saveStudents() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(dataFile))) {
            for (Student student : students) {
                writer.printf("%d|%s|%d|%s|%.2f|%s%n",
                    student.getId(), student.getName(), student.getAge(),
                    student.getCourse(), student.getGrade(), student.getEmail());
            }
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }
    
    private void loadStudents() {
        File file = new File(dataFile);
        if (!file.exists()) {
            // Create sample data
            addSampleData();
            return;
        }
        
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length >= 6) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String course = parts[3];
                    double grade = Double.parseDouble(parts[4]);
                    String email = parts[5];
                    
                    students.add(new Student(id, name, age, course, grade, email));
                    nextId = Math.max(nextId, id + 1);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading students: " + e.getMessage());
            addSampleData();
        }
    }
    
    private void addSampleData() {
        addStudent("Alice Johnson", 20, "Computer Science", 85.5, "alice@email.com");
        addStudent("Bob Smith", 22, "Mathematics", 92.0, "bob@email.com");
        addStudent("Charlie Brown", 21, "Physics", 78.5, "charlie@email.com");
        addStudent("Diana Prince", 19, "Computer Science", 88.0, "diana@email.com");
        addStudent("Eve Wilson", 23, "Mathematics", 95.5, "eve@email.com");
        addStudent("Frank Miller", 20, "Physics", 67.0, "frank@email.com");
        addStudent("Grace Lee", 21, "Computer Science", 91.5, "grace@email.com");
        addStudent("Henry Davis", 22, "Mathematics", 73.0, "henry@email.com");
    }
}