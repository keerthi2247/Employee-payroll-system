package service;

public class PayrollService {

    public double hra(double basic) {
        return basic * 0.20;
    }

    public double pf(double basic) {
        return basic * 0.12;
    }

    public double tax(double basic) {
        if (basic < 25000) return 0;
        else if (basic < 50000) return basic * 0.10;
        else return basic * 0.20;
    }

    public double netSalary(double basic) {
        return basic + hra(basic) - pf(basic) - tax(basic);
    }
}
