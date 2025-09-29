import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMain {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        List<Integer> result = numbers.stream()
                .filter(x -> x > 0)           // Фильтруем положительные числа
                .filter(x -> x % 2 == 0)      // Фильтруем четные числа
                .sorted()                     // Сортируем числа по возрастанию
                .collect(Collectors.toList()); // Закрываем стрим и собираем все в итоговый лист

        result.forEach(System.out::println); // Печатаем результат
    }
}
