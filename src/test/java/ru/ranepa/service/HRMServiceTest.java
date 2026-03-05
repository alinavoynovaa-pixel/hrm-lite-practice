package ru.ranepa.service;

import org.junit.jupiter.api.Test;
import ru.ranepa.model.Employee;
import ru.ranepa.reprository.EmployeeReprository;
import ru.ranepa.reprository.EmployeeReprositoryImpl;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тестируем service-слой:
 * - средняя зарплата
 * - топ по зарплате
 * - поведение на пустом списке
 * ВАЖНО: тесты не используют Scanner и не требуют ручного ввода.
 */
public class HRMServiceTest {

    @Test
    void shouldCalculateAverageSalary() {
        // GIVEN: создаем репозиторий и сервис
        EmployeeReprository reprository = new EmployeeReprositoryImpl();
        HRMService service = new HRMServiceImpl(reprository);

        // Добавляем 3 сотрудников с зарплатами 100, 200, 300
        // ВАЖНО: конструктор Employee у тебя принимает BigDecimal (судя по ошибкам ранее)
        service.addEmployee(new Employee("A", "Dev", BigDecimal.valueOf(100), LocalDate.now()));
        service.addEmployee(new Employee("B", "Dev", BigDecimal.valueOf(200), LocalDate.now()));
        service.addEmployee(new Employee("C", "QA",  BigDecimal.valueOf(300), LocalDate.now()));

        // WHEN: считаем среднюю
        BigDecimal avg = service.calculateAverageSalary();

        // THEN: ожидаем 200.00 (у нас scale=2 в сервисе)
        assertEquals(new BigDecimal("200.00"), avg);
    }

    @Test
    void shouldFindTopPaidEmployee() {
        // GIVEN
        EmployeeReprository repository = new EmployeeReprositoryImpl();
        HRMService service = new HRMServiceImpl(repository);

        service.addEmployee(new Employee("A", "Dev", BigDecimal.valueOf(100), LocalDate.now()));
        service.addEmployee(new Employee("B", "Dev", BigDecimal.valueOf(500), LocalDate.now()));
        service.addEmployee(new Employee("C", "QA",  BigDecimal.valueOf(300), LocalDate.now()));

        // WHEN
        var top = service.findTopPaidEmployee();

        // THEN
        assertTrue(top.isPresent());
        assertEquals("B", top.get().getName());
        assertEquals(new BigDecimal("500"), top.get().getSalary());
    }

    @Test
    void topPaidShouldBeEmptyWhenNoEmployees() {
        // GIVEN
        EmployeeReprository repository = new EmployeeReprositoryImpl();
        HRMService service = new HRMServiceImpl(repository);

        // WHEN
        var top = service.findTopPaidEmployee();

        // THEN
        assertTrue(top.isEmpty());
    }
}
