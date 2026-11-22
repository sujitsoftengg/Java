package Ch23_ExecutorService.Chalanges.ThreadPool;

public class PrintTask implements Runnable {

    private int randomNumber(){
        int number =(int) (Math.floor(Math.random()*5+1));
        return number;
    }

    @Override
    public void run() {
            Thread current = Thread.currentThread();
            System.out.printf("\n Current Thread : %s \n", current.getName());
//            System.out.printf("\nRandom Number : %d \n", randomNumber());
            try {
                Thread.sleep(randomNumber() * 1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.printf("\n Current Thread : %s \n", current.getName());

            /*
                for (int i = 1; i <= 10; i++) {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.printf("\n%d", i);

                }
            */

    }
}
