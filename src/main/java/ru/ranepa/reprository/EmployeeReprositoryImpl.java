package ru.ranepa.reprository;

import ru.ranepa.model.Employee;
import ru.ranepa.reprository.EmployeeReprository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Реализация репозитория в памяти (In-Memory).
 */
public class EmployeeReprositoryImpl implements EmployeeReprository {

    // Хранилище сотрудников
    private final Map<Long, Employee> employees = new HashMap<>();

    // Следующий id
    private static long nextId = 1;

    @Override
    public String save(Employee employee) {

        if (employee == null) {
            return "Ошибка: сотрудник не передан";
        }

        // Назначаем id
        employee.setId(nextId++);

        // Сохраняем
        employees.put(employee.getId(), employee);

        return "Сотрудник " + employee.getId() +
                " " + employee.getName() +
                " добавлен";
    }

    @Override
    public Optional<Employee> findById(long id) {
        return Optional.ofNullable(employees.get(id));
    }

    @Override
    public Iterable<Employee> findAll() {
        return employees.values();
    }

    @Override
    public String delete(long id) {

        Employee removed = employees.remove(id);

        if (removed == null) {
            return "Сотрудник с id=" + id + " не найден";
        }

        return "Сотрудник " + removed.getId() +
                " " + removed.getName() +
                " удалён";
    }
}