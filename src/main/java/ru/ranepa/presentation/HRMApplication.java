package ru.ranepa.presentation;

import ru.ranepa.model.Employee;
import ru.ranepa.reprository.EmployeeReprository;
import ru.ranepa.reprository.EmployeeReprositoryImpl;
import ru.ranepa.service.HRMService;
import ru.ranepa.service.HRMServiceImpl;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.util.Scanner;

public class HRMApplication {

    public static void main(String[] args) {

        EmployeeReprository repository = new EmployeeReprositoryImpl();
        HRMService service = new HRMServiceImpl(repository);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            System.out.println("6. Sort employees");

            switch (choice) {
                case "1" -> showAll(repository);
                case "2" -> addEmployee(repository, scanner);
                case "3" -> deleteEmployee(repository, scanner);
                case "4" -> findEmployee(repository, scanner);
                case "5" -> showStatistics(service);
                case "6" -> sortEmployees(repository, scanner);
                case "0" -> {
                    System.out.println("Выход из программы.");
                    exportToCsv(repository);
                    System.out.println("Выход из программы.");
                    return;
                    return;
                }
                default -> System.out.println("Неверный выбор.");
            import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
            }



            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== HRM System Menu ===");
        System.out.println("1. Show all employees");
        System.out.println("2. Add employee");
        System.out.println("3. Delete employee");
        System.out.println("4. Find employee by ID");
        System.out.println("5. Show statistics");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void showAll(EmployeeReprository repository) {
        boolean empty = true;
        for (Employee e : repository.findAll()) {
            empty = false;
            System.out.println(e);
        }
        if (empty) {
            System.out.println("Список пуст.");
        }
    }

    private static void addEmployee(EmployeeReprository repository, Scanner scanner) {
        try {
            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            System.out.print("Enter position: ");
            String position = scanner.nextLine();

            double salary = readDouble(scanner, "Enter salary: ");
            LocalDate hireDate = readDate(scanner, "Enter hire date (YYYY-MM-DD): ");

            Employee employee = new Employee(name, position, salary, hireDate);
            repository.save(employee);

            System.out.println("Employee added successfully with ID: " + employee.getId());

        } catch (IllegalArgumentException ex) {
            System.out.println("Ошибка: " + ex.getMessage());
        }
    }

    private static void deleteEmployee(EmployeeReprository repository, Scanner scanner) {
        Long id = readLong(scanner, "Enter ID to delete: ");

        // delete возвращает String, а не boolean
        String result = repository.delete(id);

        System.out.println(result);
    }

    private static void findEmployee(EmployeeReprository repository, Scanner scanner) {
        Long id = readLong(scanner, "Enter ID to find: ");

        Optional<Employee> employee = repository.findById(id);
        if (employee.isPresent()) {
            System.out.println(employee.get());
        } else {
            System.out.println("Сотрудник не найден.");
        }
    }

    private static void showStatistics(HRMService service) {
        System.out.println("Average salary: " + service.calculateAverageSalary());

        Optional<Employee> top = service.findTopPaidEmployee();
        if (top.isPresent()) {
            System.out.println("Top paid employee: " + top.get());
        } else {
            System.out.println("Список пуст.");
        }
    }

    // ===== Безопасный ввод =====

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Введите корректное число (например 1500.0).");
            }
        }
    }

    private static Long readLong(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Введите корректный ID (например 1).");
            }
        }
    }

    private static LocalDate readDate(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException ex) {
                System.out.println("Дата должна быть в формате YYYY-MM-DD (например 2026-02-26).");
            }
        }
    }
}
private static void sortEmployees(EmployeeReprository repository, Scanner scanner) {
    List<Employee> list = new ArrayList<>();
    for (Employee e : repository.findAll()) {
        list.add(e);
    }

    if (list.isEmpty()) {
        System.out.println("Список пуст.");
        return;
    }

    System.out.println("Sort by:");
    System.out.println("1) Hire date");
    System.out.println("2) Surname (last word in name)");
    System.out.print("Choose: ");

    String choice = scanner.nextLine().trim();

    if ("1".equals(choice)) {
        list.sort(Comparator.comparing(Employee::getHireDate));
    } else if ("2".equals(choice)) {
        list.sort(Comparator.comparing(HRMApplication::extractSurname, String.CASE_INSENSITIVE_ORDER));
    } else {
        System.out.println("Неверный выбор.");
        return;
    }

    for (Employee e : list) {
        System.out.println(e);
    }
}

private static String extractSurname(Employee e) {
    if (e == null || e.getName() == null) return "";
    String name = e.getName().trim();
    if (name.isEmpty()) return "";
    String[] parts = name.split("\\s+");
    return parts[parts.length - 1];
}

private static void exportToCsv(EmployeeReprository repository) {
    Path file = Path.of("employees.csv");

    List<String> lines = new ArrayList<>();
    lines.add("id,name,position,salary,hireDate");

    for (Employee e : repository.findAll()) {
        String line = e.getId() + "," +
                escapeCsv(e.getName()) + "," +
                escapeCsv(e.getPosition()) + "," +
                (e.getSalary() == null ? "" : e.getSalary()) + "," +
                (e.getHireDate() == null ? "" : e.getHireDate());
        lines.add(line);
    }

    try {
        Files.write(file, lines);
        System.out.println("Список сотрудников сохранён в файл: " + file.toAbsolutePath());
    } catch (IOException ex) {
        System.out.println("Ошибка сохранения в файл: " + ex.getMessage());
    }
}

private static String escapeCsv(String s) {
    if (s == null) return "";
    String v = s.replace("\"", "\"\"");
    if (v.contains(",") || v.contains("\"") || v.contains("\n")) {
        return "\"" + v + "\"";
    }
    return v;
}