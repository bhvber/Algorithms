import java.util.Scanner;

public class WordReverser {
    private String word;

    public WordReverser(String word) {
        this.word = word;
    }

    public String reverse() {
        return new StringBuilder(word).reverse().toString();
    }

    public static WordReverser fromInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите слово: ");
        String word = scanner.nextLine();
        return new WordReverser(word);
    }

    public void run() {
        System.out.println("Результат: " + reverse());
    }

    public static void main(String[] args) {
        WordReverser reverser = WordReverser.fromInput();
        reverser.run();
    }
}