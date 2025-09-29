import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        int[] array = {1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4};
        for (int num : array) {
            numbers.add(num);
        }

        // Находим положительные и четные числа
        ArrayList<Integer> result = new ArrayList<>();
        for (int number : numbers) {
            if (number > 0 && number % 2 == 0) {
                result.add(number);
            }
        }

        // Сортируем коллекцию по возрастанию
        Collections.sort(result);

        // Печатаем коллекцию
        for (int num : result) {
            System.out.println(num);
        }
    }
}
