package ru.ranepa.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.ranepa.model.Employee;
import ru.ranepa.reprository.EmployeeReprository;
import ru.ranepa.reprository.EmployeeReprositoryImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class HRMServiceTest {

    private EmployeeReprository repository;
    private HRMService service;

    @BeforeEach
    void setUp() {
        repository = new EmployeeReprositoryImpl();
        service = new HRMServiceImpl(repository);
    }

    @Test
    void shouldCalculateAverageSalary() {
        // Given
        service.addEmployee(new Employee("Ivan Ivanov", "Dev", 100.0, LocalDate.of(2024, 1, 10)));
        service.addEmployee(new Employee("Petr Petrov", "Dev", 200.0, LocalDate.of(2024, 2, 10)));
        service.addEmployee(new Employee("Anna Sidorova", "QA", 300.0, LocalDate.of(2024, 3, 10)));

        // When
        BigDecimal avg = service.calculateAverageSalary();

        // Then (в сервисе scale=2)
        assertEquals(new BigDecimal("200.00"), avg);
    }

    @Test
    void shouldReturnTopPaidEmployee() {
        // Given
        service.addEmployee(new Employee("A A", "Dev", 100.0, LocalDate.of(2024, 1, 1)));
        service.addEmployee(new Employee("B B", "Dev", 500.0, LocalDate.of(2024, 1, 2)));
        service.addEmployee(new Employee("C C", "QA", 300.0, LocalDate.of(2024, 1, 3)));

        // When
        Optional<Employee> top = service.findTopPaidEmployee();

        // Then
        assertTrue(top.isPresent());
        assertEquals("B B", top.get().getName());
        assertEquals(new BigDecimal("500.0"), top.get().getSalary());
    }

    @Test
    void shouldReturnEmptyAndZeroForEmptyRepository() {
        // When
        BigDecimal avg = service.calculateAverageSalary();
        Optional<Employee> top = service.findTopPaidEmployee();

        // Then
        assertEquals(BigDecimal.ZERO, avg);
        assertTrue(top.isEmpty());
    }

    @Test
    void shouldFilterByPositionIgnoreCase() {
        // Given
        service.addEmployee(new Employee("Ivan Ivanov", "Dev", 100.0, LocalDate.now()));
        service.addEmployee(new Employee("Petr Petrov", "DEV", 200.0, LocalDate.now()));
        service.addEmployee(new Employee("Anna Sidorova", "QA", 300.0, LocalDate.now()));

        // When
        List<Employee> devs = service.filterByPosition("dev");

        // Then
        assertEquals(2, devs.size());
    }
}