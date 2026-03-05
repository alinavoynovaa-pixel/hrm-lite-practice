package ru.ranepa.service;

import ru.ranepa.model.Employee;
import ru.ranepa.reprository.EmployeeReprository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Бизнес-логика.
 * ВАЖНО: salary у Employee = BigDecimal
 * ВАЖНО: repository.save/delete возвращают String (сообщение)
 */
public class HRMServiceImpl implements HRMService {

    private final EmployeeReprository reprository;

    public HRMServiceImpl(EmployeeReprository reprository) {
        this.reprository = reprository;
    }

    @Override
    public String addEmployee(Employee employee) {

        // ===== Проверки (валидация), чтобы программа не "падала" из-за плохих данных =====
        if (employee == null) {
            return "Ошибка: сотрудник не передан (null)";
        }

        if (employee.getName() == null || employee.getName().isBlank()) {
            return "Ошибка: имя не может быть пустым";
        }

        if (employee.getPosition() == null || employee.getPosition().isBlank()) {
            return "Ошибка: должность не может быть пустой";
        }

        if (employee.getSalary() == null) {
            return "Ошибка: зарплата не может быть пустой";
        }

        // BigDecimal нельзя сравнивать через <, используем compareTo
        if (employee.getSalary().compareTo(BigDecimal.ZERO) < 0) {
            return "Ошибка: зарплата не может быть отрицательной";
        }

        if (employee.getHireDate() == null) {
            return "Ошибка: дата приема на работу не может быть пустой";
        }

        // Сохраняем через repository (он возвращает сообщение)
        return reprository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        for (Employee e : reprository.findAll()) {
            list.add(e);
        }
        return list;
    }

    @Override
    public Optional<Employee> findEmployeeById(Long id) {
        return reprository.findById(id);
    }

    @Override
    public String deleteEmployee(Long id) {
        // repository.delete возвращает String
        return reprository.delete(id);
    }

    @Override
    public BigDecimal calculateAverageSalary() {
        List<Employee> employees = getAllEmployees();

        if (employees.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal sum = BigDecimal.ZERO;

        // sum = sum + salary
        for (Employee e : employees) {
            if (e.getSalary() != null) {
                sum = sum.add(e.getSalary());
            }
        }

        // average = sum / count
        // деление BigDecimal требует scale и rounding, иначе может быть ArithmeticException
        return sum.divide(BigDecimal.valueOf(employees.size()), 2, RoundingMode.HALF_UP);
    }

    @Override
    public Optional<Employee> findTopPaidEmployee() {
        List<Employee> employees = getAllEmployees();

        if (employees.isEmpty()) {
            return Optional.empty();
        }

        Employee top = employees.get(0);

        for (Employee e : employees) {
            // сравниваем BigDecimal через compareTo
            if (e.getSalary() != null && top.getSalary() != null) {
                if (e.getSalary().compareTo(top.getSalary()) > 0) {
                    top = e;
                }
            }
        }

        return Optional.of(top);
    }

    @Override
    public List<Employee> filterByPosition(String position) {
        List<Employee> result = new ArrayList<>();

        if (position == null || position.isBlank()) {
            return result;
        }

        for (Employee e : getAllEmployees()) {
            if (e.getPosition() != null && e.getPosition().equalsIgnoreCase(position.trim())) {
                result.add(e);
            }
        }

        return result;
    }
}