package main;

import dao.EmployeeDAO;
import model.Employee;
import service.PayrollService;
import util.SalaryAnalytics;

import java.util.*;

public class PayrollApp {

    private static Scanner sc = new Scanner(System.in);
    private static EmployeeDAO dao = new EmployeeDAO();
    private static List<Employee> employees = new ArrayList<>();
    private static PayrollService payroll = new PayrollService();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== Employee Payroll System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Generate Payroll");
            System.out.println("4. Salary Analytics");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> generatePayroll();
                case 4 -> analytics();
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static void addEmployee() {
        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Department: ");
        String dept = sc.next();

        System.out.print("Basic Salary: ");
        double sal = sc.nextDouble();

        System.out.print("Email: ");
        String email = sc.next();

        Employee emp = new Employee(name, dept, sal, email);
        dao.addEmployee(emp);

        System.out.println("Employee added!");
    }

    private static void viewEmployees() {
        employees = dao.getAllEmployees();
        employees.forEach(System.out::println);
    }

    private static void generatePayroll() {
        viewEmployees();
        System.out.print("Enter employee ID: ");
        int id = sc.nextInt();

        for (Employee e : employees) {
            if (e.getId() == id) {
                double net = payroll.netSalary(e.getBasicSalary());
                System.out.println("Net Salary for " + e.getName() + " = " + net);
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    private static void analytics() {
        viewEmployees();
        System.out.println("\n--- Salary Analytics ---");

        System.out.println("Average Salary: " + SalaryAnalytics.averageSalary(employees));
        System.out.println("Highest Salary Employee: " + SalaryAnalytics.highestSalary(employees));

        System.out.println("\nDepartment Wise Grouping:");
        SalaryAnalytics.groupByDepartment(employees).forEach((dept, list) -> {
            System.out.println(dept + " : " + list.size() + " employees");
        });
    }
}
