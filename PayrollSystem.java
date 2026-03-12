 import java.util.ArrayList;
import java.util.Scanner;

public class PayrollSystem {
    // List to store all employees (Polymorphism: List of superclass/interface type)
    private static ArrayList<Employee> employeeList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-load a department for simplicity
        Department itDept = new Department("IT Department", "IT-01");
        Department hrDept = new Department("Human Resources", "HR-01");

        while (true) {
            printMenu();
            int choice = getIntInput("");

            switch (choice) {
                case 1:
                    addFullTimeEmployee();
                    break;
                case 2:
                    addPartTimeEmployee();
                    break;
                case 3:
                    addContractEmployee();
                    break;
                case 4:
                    displayAllEmployees();
                    break;
                case 5:
                    System.out.println("Exiting System...");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== EMPLOYEE PAYROLL SYSTEM ===");
        System.out.println("1. Add Full-Time Employee");
        System.out.println("2. Add Part-Time Employee");
        System.out.println("3. Add Contract Employee");
        System.out.println("4. Display All Employees & Payroll");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }

    // Helper method to handle string input
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    // Helper method to handle integer input
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        int val = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return val;
    }
    
    // Helper method to handle double input
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        double val = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        return val;
    }

    private static void addFullTimeEmployee() {
        System.out.println("\n--- Add Full-Time Employee ---");
        String name = getStringInput("Enter Name: ");
        int id = getIntInput("Enter ID: ");
        String deptName = getStringInput("Enter Department Name: ");
        String deptCode = getStringInput("Enter Department Code: ");
        double salary = getDoubleInput("Enter Monthly Salary: ");

        Department dept = new Department(deptName, deptCode);
        Employee emp = new FullTimeEmployee(name, id, dept, salary);
        employeeList.add(emp);
        System.out.println("Full-Time Employee added successfully!");
    }

    private static void addPartTimeEmployee() {
        System.out.println("\n--- Add Part-Time Employee ---");
        String name = getStringInput("Enter Name: ");
        int id = getIntInput("Enter ID: ");
        String deptName = getStringInput("Enter Department Name: ");
        String deptCode = getStringInput("Enter Department Code: ");
        double rate = getDoubleInput("Enter Hourly Rate: ");
        int hours = getIntInput("Enter Hours Worked: ");

        Department dept = new Department(deptName, deptCode);
        Employee emp = new PartTimeEmployee(name, id, dept, rate, hours);
        employeeList.add(emp);
        System.out.println("Part-Time Employee added successfully!");
    }

    private static void addContractEmployee() {
        System.out.println("\n--- Add Contract Employee ---");
        String name = getStringInput("Enter Name: ");
        int id = getIntInput("Enter ID: ");
        String deptName = getStringInput("Enter Department Name: ");
        String deptCode = getStringInput("Enter Department Code: ");
        double fee = getDoubleInput("Enter Contract Fee: ");
        double bonus = getDoubleInput("Enter Bonus: ");

        Department dept = new Department(deptName, deptCode);
        Employee emp = new ContractEmployee(name, id, dept, fee, bonus);
        employeeList.add(emp);
        System.out.println("Contract Employee added successfully!");
    }

    private static void displayAllEmployees() {
        System.out.println("\n--- Payroll Report ---");
        if (employeeList.isEmpty()) {
            System.out.println("No employees to display.");
        } else {
            double totalPayroll = 0;
            System.out.println("-----------------------------------------------------------------");
            for (Employee emp : employeeList) {
                emp.displayInfo();
                double salary = emp.calculateSalary();
                System.out.printf("Total Salary: RM%.2f", salary);
                System.out.println("\n-----------------------------------------------------------------");
                totalPayroll += salary;
            }
            System.out.printf("Total Company Payroll: RM%.2f\n", totalPayroll);
        }
    }
}