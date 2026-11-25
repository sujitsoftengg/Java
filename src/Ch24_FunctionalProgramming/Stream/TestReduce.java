package Ch24_FunctionalProgramming.Stream;

import java.util.List;
import java.util.function.BinaryOperator;

public class TestReduce {

    static void main(String[] args) {
        List<Integer> numbers = List.of(5, 8, 9, 11, 25, 65, 11, 25, 30);

        // Normal Programming
        int sum = 0;
        for (int num : numbers){
            num += sum;
        }
        System.out.println(sum);

        // Functional Programming
       int functionalSum =  numbers.stream()
                                    .reduce(0, new BinaryOperator<Integer>() {
                                        @Override
                                        public Integer apply(Integer integer, Integer integer2) {
                                            return integer + integer2;
                                        }
                                    });

        System.out.println(functionalSum);


        // Lambda Programming
        int lambdaSum = numbers.stream()
                .reduce(0, (a, b) -> a + b);




    }

}
