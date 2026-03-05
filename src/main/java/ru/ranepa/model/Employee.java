package ru.ranepa.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Модель сотрудника.
 * Просто хранит данные.
 */
public class Employee {

    private long id;
    private String name;
    private String position;
    private BigDecimal salary;
    private LocalDate hireDate;

    /**
     * Конструктор.
     * id НЕ назначается здесь!
     * Его будет назначать Repository.
     */
    public Employee(String name,
                    String position,
                    double salary,
                    LocalDate hireDate) {

        this.name = name;
        this.position = position;
        this.salary = BigDecimal.valueOf(salary);
        this.hireDate = hireDate;
    }

    // ===== GETTERS =====

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    // ===== SETTERS =====

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                ", hireDate=" + hireDate +
                '}';
    }
}