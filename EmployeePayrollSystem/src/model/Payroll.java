package model;

public class Payroll {

    private int empId;
    private double hra;
    private double pf;
    private double tax;
    private double netSalary;
    private String month;

    public Payroll(int empId, double hra, double pf, double tax, double netSalary, String month) {
        this.empId = empId;
        this.hra = hra;
        this.pf = pf;
        this.tax = tax;
        this.netSalary = netSalary;
        this.month = month;
    }

    public int getEmpId() { return empId; }
    public double getHra() { return hra; }
    public double getPf() { return pf; }
    public double getTax() { return tax; }
    public double getNetSalary() { return netSalary; }
    public String getMonth() { return month; }
}
