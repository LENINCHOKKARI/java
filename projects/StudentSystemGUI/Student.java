/**
 * Student data model - shared by both GUI and Web interfaces
 */
public class Student {
    private int id;
    private String name;
    private int age;
    private String course;
    private double grade;
    private String email;
    
    public Student(int id, String name, int age, String course, double grade, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.grade = grade;
        this.email = email;
    }
    
    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }
    public double getGrade() { return grade; }
    public String getEmail() { return email; }
    
    // Setters
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }
    public void setGrade(double grade) { this.grade = grade; }
    public void setEmail(String email) { this.email = email; }
    
    // Get letter grade
    public String getLetterGrade() {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }
    
    // Get status
    public String getStatus() {
        return grade >= 60 ? "Passing" : "Failing";
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | %s (%d) | %s | Grade: %.1f (%s)", 
            id, name, age, course, grade, getLetterGrade());
    }
    
    // For table display
    public Object[] toTableRow() {
        return new Object[]{id, name, age, course, grade, getLetterGrade(), getStatus()};
    }
}