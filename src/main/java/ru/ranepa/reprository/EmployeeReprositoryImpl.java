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
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }

    @Override
    public String delete(Long id) {
        Employee removed = employees.remove(id);
        if (removed == null) {
            return "Сотрудник с id=" + id + " не найден";
        }
        return "Сотрудник " + removed.getId() + " " + removed.getName() + " удалён";
    }

        Employee removed = employees.remove(id);

        if (removed == null) {
            return "Сотрудник с id=" + id + " не найден";
        }

        return "Сотрудник " + removed.getId() +
                " " + removed.getName() +
                " удалён";
    }
}