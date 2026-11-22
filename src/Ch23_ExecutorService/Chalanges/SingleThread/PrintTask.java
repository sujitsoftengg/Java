package Ch23_ExecutorService.Chalanges.SingleThread;

public class PrintTask implements Runnable {
    private int counter = 0;

    public PrintTask(int counter){
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i <= counter; i++) {
            System.out.printf("%d", i);
        }

        System.out.printf("\nThread Name is : %s", Thread.currentThread().getName());
    }
}
