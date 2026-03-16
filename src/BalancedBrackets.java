import java.util.*;

public class BalancedBrackets {

    /**
     * Проверяет, является ли строка со скобками сбалансированной.
     *
     * @param string Строка, содержащая только символы скобок
     * @return true если строка сбалансирована, false в противном случае
     */
    public static boolean isBalanced(String string) {
//        Deque<Character> stack = new ArrayDeque<>();
        Stack<Character> stack = new Stack<>();

        for (char c : string.toCharArray()) {
            switch (c) {
                case '(':
                case '{':
                case '[':
                    stack.push(c);
                    break;

                case ')':
                    if (stack.isEmpty() || stack.pop() != '(') return false;
                    break;

                case '}':
                    if (stack.isEmpty() || stack.pop() != '{') return false;
                    break;

                case ']':
                    if (stack.isEmpty() || stack.pop() != '[') return false;
                    break;

                default:
                    // Игнорируем другие символы (если нужно)
                    break;
            }
        }

        return stack.isEmpty();
    }

    /**
     * Тестирование функции
     */
    public static void main(String[] args) {
        // Создаем тестовые случаи
        Object[][] testCases = {
                {"()", true},
                {"({[]})", true},
                {"(]", false},
                {"([)]", false},
                {"", true},  // Пустая строка считается сбалансированной
                {"{", false},
                {"}", false},
                {"[]{}()", true},
                {"[{()}]", true}
        };

        // Запускаем тесты
        for (Object[] testCase : testCases) {
            String testString = (String) testCase[0];
            boolean expected = (boolean) testCase[1];

            boolean result = isBalanced(testString);

            System.out.printf("Ввод: '%s' → Вывод: %b (Ожидалось: %b)%n",
                    testString, result, expected);

            assert result == expected : "Ошибка для строки '" + testString + "'";
        }

        System.out.println("\nВсе тесты пройдены успешно!");

    }
}