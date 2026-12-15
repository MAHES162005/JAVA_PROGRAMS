import java.util.*;

class Employee {
    int id;
    String name;
    double salary;
    String department;
    Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
        System.out.println("----------------------");
    }
}
public class EmployeeManagement {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    System.out.print("Enter Department: ");
                    String dept = sc.next();

                    employees.add(new Employee(id, name, salary, dept));
                    System.out.println("Employee Added Successfully!");
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No Employees Found!");
                    } else {
                        for (int i = 0; i < employees.size(); i++) {
                            employees.get(i).display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < employees.size(); i++) {
                        if (employees.get(i).id == searchId) {
                            employees.get(i).display();
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Employee Not Found!");
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Update: ");
                    int updateId = sc.nextInt();
                    found = false;

                    for (int i = 0; i < employees.size(); i++) {
                        Employee e = employees.get(i);

                        if (e.id == updateId) {
                            System.out.print("Enter New Name: ");
                            String newName = sc.next();

                            System.out.print("Enter New Salary: ");
                            double newSalary = sc.nextDouble();

                            System.out.print("Enter New Department: ");
                            String newDept = sc.next();

                            employees.set(i, new Employee(
                                e.id, newName, newSalary, newDept
                            ));

                            System.out.println("Employee Updated Successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Employee Not Found!");
                    break;

                case 5:
                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = sc.nextInt();
                    found = false;
                    for (int i = 0; i < employees.size(); i++) {
                        if (employees.get(i).id == deleteId) {
                            employees.remove(i);
                            System.out.println("Employee Deleted Successfully!");
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Employee Not Found!");
                    break;
                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}