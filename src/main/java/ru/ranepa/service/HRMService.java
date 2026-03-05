package ru.ranepa.service;

import ru.ranepa.model.Employee;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface HRMService {

    // Добавление сотрудника: возвращаем сообщение (как делает repository.save)
    String addEmployee(Employee employee);

    // Получить всех сотрудников
    List<Employee> getAllEmployees();

    // Найти по id
    Optional<Employee> findEmployeeById(Long id);

    // Удалить: возвращаем сообщение (как делает repository.delete)
    String deleteEmployee(Long id);

    // Средняя зарплата (BigDecimal, чтобы не терять точность)
    BigDecimal calculateAverageSalary();

    // Самый высокооплачиваемый
    Optional<Employee> findTopPaidEmployee();

    // Фильтрация по должности
    List<Employee> filterByPosition(String position);
}