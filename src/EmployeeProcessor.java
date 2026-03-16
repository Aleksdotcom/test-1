import java.util.*;
import java.util.stream.Collectors;

public class EmployeeProcessor {

    public static void main(String[] args) {
        // Исходные данные
        List<Map<String, String>> employees = createEmployeesList();

        // 1. Вывести средний возраст всех сотрудников
        double averageAge = calculateAverageAge(employees);
        System.out.printf("Средний возраст сотрудников: %.1f лет%n", averageAge);

        // 2. Вывести имена всех сотрудников младше 30
        List<String> namesUnder30 = getNamesUnder(employees, 30);
        System.out.println("Сотрудники младше 30: " + namesUnder30);

        // 3. Вывести имена сотрудников с зарплатой в рублях
        List<String> namesWithRubSalary = getNamesWithRubSalary(employees, Currency.RUB);
        System.out.println("Сотрудники с зарплатой в рублях: " + namesWithRubSalary);
    }

    /**
     * Создает тестовые данные согласно таблице
     */
    private static List<Map<String, String>> createEmployeesList() {
        List<Map<String, String>> employees = new ArrayList<>();

        employees.add(createEmployee("Максим", "32", "Middle java dev", "$ 1200"));
        employees.add(createEmployee("Иван", "25", "Junior java dev", "50000 ₽"));
        employees.add(createEmployee("Мария", "35", "Senior java automation QA", "160000 ₽"));
        employees.add(createEmployee("Петр", "28", "Dev-ops", "$ 1700"));
        employees.add(createEmployee("Анна", "31", "Middle functional tester", "€ 1100"));
        employees.add(createEmployee("Кирилл", "36", "Senior java dev", "€ 2500"));
        employees.add(createEmployee("Дмитрий", "22", "Junior java automation QA", "45000 ₽"));

        return employees;
    }

    /**
     * Вспомогательный метод для создания одной записи сотрудника
     */
    private static Map<String, String> createEmployee(String name, String age, String position, String salary) {
        Map<String, String> employee = new HashMap<>();
        employee.put("Имя", name);
        employee.put("Возраст", age);
        employee.put("Должность", position);
        employee.put("Зарплата", salary);
        return employee;
    }

    /**
     * Задание 1: Вычисляет средний возраст всех сотрудников
     */
    public static double calculateAverageAge(List<Map<String, String>> employees) {
        return employees.stream()
                .mapToInt(emp -> Integer.parseInt(emp.get("Возраст")))
                .average()
                .orElse(0.0);
    }

    /**
     * Задание 2: Возвращает имена сотрудников младше переданной в параметре величины лет
     */
    public static List<String> getNamesUnder(List<Map<String, String>> employees, int age) {
        return employees.stream()
                .filter(emp -> Integer.parseInt(emp.get("Возраст")) < age)
                .map(emp -> emp.get("Имя"))
                .collect(Collectors.toList());
    }

    /**
     * Задание 3: Возвращает имена сотрудников с зарплатой в указанной валюте
     * Определяем по наличию символа валюты ( ₽ / $ / € ) в строке зарплаты
     */
    public static List<String> getNamesWithRubSalary(List<Map<String, String>> employees, Currency currency) {
        return employees.stream()
                .filter(emp -> emp.get("Зарплата").contains(currency.getSymbol()))
                .map(emp -> emp.get("Имя"))
                .collect(Collectors.toList());
    }


    /**
     * Enum для валют с их символами
     */
    public enum Currency {
        RUB("₽"),
        USD("$"),
        EUR("€");

        private final String symbol;

        Currency(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }

    }
}

