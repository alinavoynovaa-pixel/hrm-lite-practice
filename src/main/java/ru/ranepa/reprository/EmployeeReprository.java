package ru.ranepa.reprository;

import ru.ranepa.model.Employee;

import java.util.Optional;

public interface EmployeeReprository {

    String save(Employee employee);

    Optional<Employee> findById(Long id);

    Iterable<Employee> findAll();

    String delete(Long id);
}