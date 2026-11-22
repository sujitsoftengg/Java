package Ch23_ExecutorService.Chalanges.SingleThread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TestRunnable {

    static void main(String[] args) {
        ExecutorService threadService = Executors.newSingleThreadExecutor();

        PrintTask task1 = new PrintTask(10);
        PrintTask task2 = new PrintTask(10);
        PrintTask task3 = new PrintTask(10);
        PrintTask task4 = new PrintTask(10);

        threadService.submit(task1);
        threadService.submit(task2);
        threadService.submit(task3);
        threadService.submit(task4);

        threadService.shutdown();



    }

}
