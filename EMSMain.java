import java.util.*;

// Employee class
class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | " + salary;
    }
}

// Employee Service class
class EmployeeService {
    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("✅ Employee added successfully!");
    }

    public void updateEmployee(int id, Scanner sc) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                System.out.print("Enter new department: ");
                sc.nextLine();
                String dept = sc.nextLine();
                System.out.print("Enter new salary: ");
                double sal = sc.nextDouble();
                emp.setDepartment(dept);
                emp.setSalary(sal);
                System.out.println("✅ Employee updated successfully!");
                return;
            }
        }
        System.out.println("❌ Employee not found!");
    }

    public void deleteEmployee(int id) {
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Employee emp = iterator.next();
            if (emp.getId() == id) {
                iterator.remove();
                System.out.println("✅ Employee deleted successfully!");
                return;
            }
        }
        System.out.println("❌ Employee not found!");
    }

    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("ID | Name | Department | Salary");
        System.out.println("------------------------------------");
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }
}

// Main Class
public class EMSMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. View All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();
                    Employee emp = new Employee(id, name, dept, sal);
                    service.addEmployee(emp);
                    break;
                case 2:
                    System.out.print("Enter Employee ID to update: ");
                    int uid = sc.nextInt();
                    service.updateEmployee(uid, sc);
                    break;
                case 3:
                    System.out.print("Enter Employee ID to delete: ");
                    int did = sc.nextInt();
                    service.deleteEmployee(did);
                    break;
                case 4:
                    service.viewEmployees();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}