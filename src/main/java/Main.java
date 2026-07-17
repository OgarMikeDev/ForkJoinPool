import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        // 1. Создаём массив из 10 миллионов случайных чисел
        int[] bigArray = ThreadLocalRandom.current()
                .ints(10_000_000, 1, 100)
                .toArray();

        System.out.println("Массив создан. Начинаем суммирование...");

        // 2. Создаём пул ForkJoinPool (по умолчанию – число ядер процессора)
        /*
        todo
         Благодаря краже работы, поток,
         закончивший свою часть, может «украсть» задачи из очереди другого,
         который ещё не завершился.
         Это автоматически балансирует нагрузку,
         сокращая общее время.
         */
        ForkJoinPool pool = new ForkJoinPool();

        // 3. Создаём корневую задачу для всего массива
        SumTask rootTask = new SumTask(bigArray, 0, bigArray.length);

        // 4. Запускаем задачу и получаем результат
        long sum = pool.invoke(rootTask);

        // 5. Закрываем пул (завершаем)
        pool.shutdown();

        // 6. Выводим результат
        System.out.println("Сумма всех элементов массива: " + sum);
    }
}