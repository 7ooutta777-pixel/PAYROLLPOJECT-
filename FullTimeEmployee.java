 public class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, Department department, double monthlySalary) {
        super(name, id, department);
        this.monthlySalary = monthlySalary;
    }

    // Polymorphism: Method Overriding
    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    // Getter and Setter
    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
}