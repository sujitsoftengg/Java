package Ch23_ExecutorService.MultipleThread.FuturesThreadReturnHandle;

import java.util.concurrent.Callable;

// this clss is not proper because it is verve and class must be noune
public class FetchName implements Callable<String> {
    private final String name;

    public FetchName(String name) {
        this.name = name;
    }

    @Override
        public String call() throws Exception {
        System.out.printf("\n Getting Full Name of %s from server", name);
        Thread.sleep(4000);
        return (name + " Indian \n");
    }
}
