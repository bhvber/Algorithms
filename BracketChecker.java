import java.util.*;

public class BracketChecker {
    private String text;
    private final Map<Character, Character> pairs;

    public BracketChecker(String text) {
        this.text = text;
        this.pairs = new HashMap<>();
        pairs.put('{', '}');
        pairs.put('[', ']');
    }

    public List<String> check() {
        Stack<Character> stack = new Stack<>();
        Stack<Integer> positions = new Stack<>();
        List<String> errors = new ArrayList<>();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (pairs.containsKey(ch)) {
                stack.push(ch);
                positions.push(i);
            } else if (pairs.containsValue(ch)) {
                if (stack.isEmpty()) {
                    errors.add("Лишняя закрывающая скобка '" + ch + "' в позиции " + i);
                } else {
                    char lastOpen = stack.pop();
                    int pos = positions.pop();
                    if (pairs.get(lastOpen) != ch) {
                        errors.add("Несоответствие скобок: '" + lastOpen + "' и '" + ch +
                                "' в позициях " + pos + " и " + i);
                    }
                }
            }
        }

        while (!stack.isEmpty()) {
            char openCh = stack.pop();
            int pos = positions.pop();
            errors.add("Незакрытая скобка '" + openCh + "' в позиции " + pos);
        }

        return errors;
    }

    public String fix() {
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (pairs.containsKey(ch)) {
                stack.push(ch);
                result.append(ch);
            } else if (pairs.containsValue(ch)) {
                if (!stack.isEmpty() && pairs.get(stack.peek()) == ch) {
                    stack.pop();
                    result.append(ch);
                } else if (!stack.isEmpty()) {
                    result.append(pairs.get(stack.pop()));
                } else {
                    result.append(ch);
                }
            } else {
                result.append(ch);
            }
        }

        while (!stack.isEmpty()) {
            result.append(pairs.get(stack.pop()));
        }

        return result.toString();
    }

    public void run() {
        List<String> errors = check();
        if (errors.isEmpty()) {
            System.out.println("все верно");
        } else {
            System.out.println("есть ошибки:");
            for (String error : errors) {
                System.out.println(" - " + error);
            }
            System.out.println("\nИсправленный вариант:");
            System.out.println(fix());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите строку со скобками: ");
        String text = scanner.nextLine();
        BracketChecker checker = new BracketChecker(text);
        checker.run();
    }
}
