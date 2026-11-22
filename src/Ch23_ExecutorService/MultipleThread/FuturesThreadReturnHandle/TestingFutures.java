package Ch23_ExecutorService.MultipleThread.FuturesThreadReturnHandle;

import java.security.Provider;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


public class TestingFutures {

    static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService work = Executors.newFixedThreadPool(4);

        FetchName task1 = new FetchName("Sujit");
        FetchName task2 = new FetchName("Amit");
        FetchName task3 = new FetchName("Rohit");
        FetchName task4 = new FetchName("Raunak");

        Future<String> name1 = work.submit(task1);
        Future<String> name2 = work.submit(task2);
        Future<String> name3 = work.submit(task3);
        Future<String> name4 = work.submit(task4);

        System.out.printf("Full Name is %s", name1.get());
        System.out.printf("Full Name is %s", name2.get());
        System.out.printf("Full Name is %s", name3.get());
        System.out.printf("Full Name is %s", name4.get());


        work.shutdown();

    }


}


