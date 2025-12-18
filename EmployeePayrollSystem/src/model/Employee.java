package model;

public class Employee {

    private int id;
    private String name;
    private String department;
    private double basicSalary;
    private String email;

    public Employee(int id, String name, String department, double basicSalary, String email) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
        this.email = email;
    }

    public Employee(String name, String department, double basicSalary, String email) {
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getBasicSalary() { return basicSalary; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | " + basicSalary + " | " + email;
    }
}
