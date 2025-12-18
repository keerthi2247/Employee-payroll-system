package util;

import model.Employee;
import java.util.*;

public class SalaryAnalytics {

    public static Employee highestSalary(List<Employee> list) {
        return list.stream().max(Comparator.comparing(Employee::getBasicSalary)).orElse(null);
    }

    public static double averageSalary(List<Employee> list) {
        return list.stream().mapToDouble(Employee::getBasicSalary).average().orElse(0);
    }

    public static Map<String, List<Employee>> groupByDepartment(List<Employee> list) {
        Map<String, List<Employee>> map = new HashMap<>();

        for (Employee e : list) {
            map.computeIfAbsent(e.getDepartment(), k -> new ArrayList<>()).add(e);
        }
        return map;
    }
}
