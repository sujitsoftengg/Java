package Ch23_ExecutorService.MultipleThread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TestingMultiThreadExecutor {

    static void main(String[] args) throws InterruptedException {

        ExecutorService service = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 10; i++) {
            TaskPrint task = new TaskPrint((char)('A'+i));  // A + i means A, B, C...
            service.submit(task);
        }

        service.shutdown(); // normal shutdown
        System.out.println("\n *************************1");

        if (!service.awaitTermination(200, TimeUnit.MILLISECONDS)){
            System.out.println("\n *************************2");
//            service.shutdownNow(); // Immediate shutdown
        }

    }


}
