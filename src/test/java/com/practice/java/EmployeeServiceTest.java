package com.practice.java;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EmployeeServiceTest {

    private EmployeeService service;
    private List<Employee> staff;

    @BeforeEach
    void setUp() {
        service = new EmployeeService();
        staff = Arrays.asList(
                new Employee(1, "Charan", "IT", 50000.50),
                new Employee(2, "Anitha", "IT", 60000.50),
                new Employee(3, "Bhanu", "HR", 60000.50),
                new Employee(4, "Deepa", "HR", 40000.00),
                new Employee(5, "Esha", "FIN", 75000.00));
    }

    @Test
    void namesWithSalaryAbove_isStrictAndSorted() {
        assertEquals(Arrays.asList("Anitha", "Bhanu", "Esha"),
                service.namesWithSalaryAbove(staff, 50000.50));
    }

    @Test
    void secondHighestPaid_normalCase() {
        assertEquals(60000.50, service.secondHighestPaid(staff).get().getSalary(), 0.001);
    }

    @Test
    void secondHighestPaid_topSalaryTie_usesDistinctSalary() {
        List<Employee> tie = Arrays.asList(
                new Employee(1, "A", "IT", 90000),
                new Employee(2, "B", "IT", 90000),
                new Employee(3, "C", "IT", 70000));
        assertEquals(70000, service.secondHighestPaid(tie).get().getSalary(), 0.001);
    }

    @Test
    void secondHighestPaid_notEnoughDistinctSalaries_isEmpty() {
        List<Employee> same = Arrays.asList(
                new Employee(1, "A", "IT", 90000),
                new Employee(2, "B", "IT", 90000));
        assertTrue(service.secondHighestPaid(same).isEmpty());
        assertTrue(service.secondHighestPaid(Collections.emptyList()).isEmpty());
    }

    @Test
    void averageSalaryByDepartment_keepsDecimals() {
        Map<String, Double> avg = service.averageSalaryByDepartment(staff);
        assertEquals(55000.50, avg.get("IT"), 0.001);
        assertEquals(50000.25, avg.get("HR"), 0.001);
        assertEquals(75000.00, avg.get("FIN"), 0.001);
    }

    @Test
    void distinctEmployees_removesSameIdKeepsOrder() {
        List<Employee> dup = Arrays.asList(
                new Employee(2, "Anitha", "IT", 1),
                new Employee(1, "Charan", "IT", 1),
                new Employee(2, "Anitha (copy)", "IT", 1));
        List<Employee> result = service.distinctEmployees(dup);
        assertEquals(2, result.size());
        assertEquals(2, result.get(0).getId());
        assertEquals(1, result.get(1).getId());
    }

    @Test
    void firstNonRepeatingChar_respectsOriginalOrder() {
        assertEquals(Optional.of('t'), service.firstNonRepeatingChar("stress"));
        assertEquals(Optional.of('w'), service.firstNonRepeatingChar("swiss"));
    }

    @Test
    void firstNonRepeatingChar_edgeCases() {
        assertTrue(service.firstNonRepeatingChar("aabb").isEmpty());
        assertTrue(service.firstNonRepeatingChar("").isEmpty());
        assertTrue(service.firstNonRepeatingChar(null).isEmpty());
    }
}

