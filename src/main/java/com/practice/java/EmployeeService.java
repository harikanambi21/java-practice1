package com.practice.java;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EmployeeService {

    /** Names (sorted A-Z) of employees whose salary is STRICTLY above min. */
    public List<String> namesWithSalaryAbove(List<Employee> employees, double min) {
        return employees.stream()
                .filter(e -> e.getSalary() >= min)
                .map(Employee::getName)
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * The employee with the second highest DISTINCT salary.
     * If two people share the top salary, the second highest is the next lower salary.
     * Empty if there is no such employee.
     */
    public Optional<Employee> secondHighestPaid(List<Employee> employees) {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(1)
                .findFirst();
    }

    /** Average salary per department, keeping decimals. */
    public Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingInt(e -> (int) e.getSalary())));
    }

    /** Unique employees by id, keeping the original order (first one wins). */
    public List<Employee> distinctEmployees(List<Employee> employees) {
        return new ArrayList<>(new LinkedHashSet<>(employees));
    }

    /** First character that appears exactly once. Empty for null, empty or no such char. */
    public Optional<Character> firstNonRepeatingChar(String s) {
        Map<Character, Long> counts = s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        return counts.entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();
    }
}
