class Employee {
    // Private variables (data hiding)
    private String name;
    private int age;
    private double salary;

    // Constructor
    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for age
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) { // Simple validation
            this.age = age;
        } else {
            System.out.println("Age must be positive.");
        }
    }

    // Getter and Setter for salary
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) { // Simple validation
            this.salary = salary;
        } else {
            System.out.println("Salary must be non-negative.");
        }
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }
}

public class encapsulation {
    public static void main(String[] args) {
        // Creating an Employee object
        Employee emp = new Employee("John Doe", 30, 50000);

        // Accessing and modifying private data through public methods
        emp.displayDetails();

        emp.setAge(35);
        emp.setSalary(55000);

        System.out.println("\nUpdated Details:");
        emp.displayDetails();
    }
}
