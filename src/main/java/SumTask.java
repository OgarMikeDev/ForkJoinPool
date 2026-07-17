import java.util.concurrent.RecursiveTask;

// Задача для суммирования части массива
public class SumTask extends RecursiveTask<Long> {
    private static final int THRESHOLD = 100_000; // порог, при котором считаем напрямую
    private final int[] array;
    private final int start;
    private final int end;

    SumTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        int length = end - start;
        if (length <= THRESHOLD) {
            // Если кусок маленький – считаем сумму напрямую
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += array[i];
            }
            return sum;
        } else {
            // Иначе делим задачу на две половины
            int mid = (start + end) / 2;
            SumTask leftTask = new SumTask(array, start, mid);
            SumTask rightTask = new SumTask(array, mid, end);

            // Запускаем левую подзадачу асинхронно (fork)
            leftTask.fork();
            // Правую выполняем в текущем потоке (можно и так)
            long rightResult = rightTask.compute();
            // Ждём результат левой и суммируем
            long leftResult = leftTask.join();

            return leftResult + rightResult;
        }
    }
}