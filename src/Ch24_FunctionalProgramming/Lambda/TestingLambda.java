package Ch24_FunctionalProgramming.Lambda;

import java.util.List;

public class TestingLambda {

    public int sum(int a, int b){
        int sum = a + b;
        return sum;
    }

    public void printString(String string){
        System.out.printf(string);
    }


    static void main(String[] args) {

        TestingLambda test = new TestingLambda();
        int sum = test.sum(5,6);
        System.out.printf("Total : %d ", sum);
        test.printString("This is Sum Value");


        // toPrint -> System.out.println(toPrint)
        // (a, b) -> a + b

        /*
            (a, b) -> {
            int sum = a + b
            System.out.println(sum)
         */

        int sum = (int 5, int 4) -> (5 + 4)




    }

}
