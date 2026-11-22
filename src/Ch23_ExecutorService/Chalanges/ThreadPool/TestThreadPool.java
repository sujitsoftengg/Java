package Ch23_ExecutorService.Chalanges.ThreadPool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TestThreadPool {

    static void main(String[] args) throws InterruptedException {

        ExecutorService threadService = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 10; i++) {
            PrintTask task = new PrintTask();
            threadService.submit(task);
        }

        threadService.shutdown();

        System.out.println("*********************1");

        if (!threadService.awaitTermination(10, TimeUnit.SECONDS)){
            System.out.printf("**********************2");
            threadService.shutdownNow();
        }


    }

}
