package Ch23_ExecutorService.Chalanges.CallableExecutor;

import java.util.concurrent.Callable;


public class FactorialWork implements Callable<Long> {
    private int userWantfactorialof;

    FactorialWork(int userWantFactorialDigit){
        this.userWantfactorialof = userWantFactorialDigit;
    }

    public int getUserWantfactorialof() {
        return userWantfactorialof;
    }

    @Override
    public Long call() throws Exception {
        Thread.sleep(500);
        Long number = factorial(userWantfactorialof);
        return (Long) number;
    }

    private long factorial(int num){
        long total = 1;
        for (int i = 1; i < num; i++) {
            total *= i;
        }
        return total;
    }

}
