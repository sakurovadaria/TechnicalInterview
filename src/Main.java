import java.util.List;

public class Main {
    public static void main(String[] args) {

        String text = "a😀b😁c";
        int partSize = 2;

        List<String> result = StringSplitter.splitBySize(text, partSize);

        System.out.println("Исходная строка: " + text);
        System.out.println("Результат:");
        for (String part : result) {
            System.out.println(part);
        }
    }
}