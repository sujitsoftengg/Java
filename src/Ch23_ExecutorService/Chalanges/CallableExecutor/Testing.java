package Ch23_ExecutorService.Chalanges.CallableExecutor;

import java.util.concurrent.*;

public class Testing {

    static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService threadService = Executors.newFixedThreadPool(5);

        FactorialWork tast1 = new FactorialWork(5);
        FactorialWork tast2 = new FactorialWork(10);
        FactorialWork tast3 = new FactorialWork(15);

//        threadService.submit(tast1);
//        threadService.submit(tast2);
//        threadService.submit(tast3);

        Future<Long> f1 = threadService.submit(tast1);
        Future<Long> f2 = threadService.submit(tast2);
        Future<Long> f3 = threadService.submit(tast3);


        System.out.printf("\n Factorial of %d is %d \n", tast1.getUserWantfactorialof(), f1.get());
        System.out.printf("\n Factorial of %d is %d \n", tast2.getUserWantfactorialof(), f2.get());
        System.out.printf("\n Factorial of %d is %d \n", tast3.getUserWantfactorialof(), f3.get());


        threadService.shutdown();

        if (!threadService.awaitTermination(10, TimeUnit.SECONDS)){
            System.out.println("Thread Band Kro");
            threadService.shutdownNow();
        }


    }

}
