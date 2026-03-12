 // Abstract class implementing Interface
public abstract class Employee implements IPayable {
    // Encapsulation: Private attributes
    private String name;
    private int id;
    private Department department; // Association with Department class

    public Employee(String name, int id, Department department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    // Abstract method (must be implemented by children)
    // Note: We don't define calculateSalary here again because it comes from IPayable,
    // but we can force implementation logic in subclasses.
    
    // Method to display common info
    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Dept: " + department.toString());
    }
}