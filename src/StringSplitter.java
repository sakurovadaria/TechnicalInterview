import java.util.ArrayList;
import java.util.List;

public class StringSplitter {

    public static List<String> splitBySize(String s, int partSize) {
        if (s == null) {  // проверяем, что строка не null
            throw new IllegalArgumentException("Строка не может быть пустой.");
        }

        if (partSize <= 0) { // проверяем, что размер части положительный
            throw new IllegalArgumentException("Размер части не может быть меньше 0");
        }

        List<String> parts = new ArrayList<>(); // создаем список, куда будем добавлять части строки

        int i = 0;

        int remaining = s.codePointCount(0, s.length()); //считаем общее кол-во код-поинтов в строке, делаем один раз.

        while (remaining > 0) {
            int take = Math.min(partSize, remaining); // определяем, сколько символов взять в эту часть
            int end = s.offsetByCodePoints(i, take);  // возвращает новый char-индекс, соответсвующий границе кодовых точек.
            parts.add(s.substring(i, end)); // добавляем подстроку в список
            i = end;      // сдвигаем индекс на конец текущей части
            remaining -= take; // уменьшаем счетчик оставшихся символов
        }
        return parts; // возвращаем список полученных частей

    }
}
