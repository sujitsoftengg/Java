package Ch24_FunctionalProgramming.Stream;

import java.util.List;
import java.util.function.Consumer;

public class TestFilter {

    static void main(String[] args) {
        List<String> fruits = List.of("Apple", "Banana", "Mango", "Cherry", "Orange", "Guava");

        // List print using normally
        System.out.println("********************Normally*****************");
        System.out.println(fruits.size());
        for (String fruit : fruits){
            System.out.println(fruits);
        }

        // List print using Stream
        System.out.println("********************Stream*****************");
        fruits.stream().forEach(new Consumer<String>() {
                @Override
                public void accept(String fruit) {
                    System.out.println(fruit);
                }
            }
        );

        // With Filter
        System.out.println("********************Filter*****************");

        fruits.stream()
                .filter(fruit -> fruit.endsWith("e"))
                .forEach(fruit -> System.out.println(fruit));


    }


}
