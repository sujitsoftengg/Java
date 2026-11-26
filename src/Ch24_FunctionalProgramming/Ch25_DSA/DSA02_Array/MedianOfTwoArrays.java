package Ch24_FunctionalProgramming.Ch25_DSA.DSA02_Array;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MedianOfTwoArrays {

    static void main(String[] args) {
        int[] arr1 = new int[] {5, 6, 5, 9};
        int[] arr2 = new int[] {1, 4, 6, 9};

        int[] newArr = arrayCombined(arr1, arr2);
        System.out.println(newArr.toString());
        Arrays.sort(newArr);
        for (int arr : newArr){
            System.out.printf("%d ",arr);
        }

        int midNum = medianNumInArray(newArr);
        System.out.println("\nMedian Num = " + midNum);


    }


    public static int[] arrayCombined(int[] ArNum1, int[] ArNum2){
        // Create a new array
        int[] mergedArray = new int[ArNum1.length + ArNum2.length];

        // Copy First Array and Second Array
        // System.arraycopy(source, sourcePos, destination, destinationPos, length)

        /*
            source	जिस array से data copy करना है
            sourcePos	Source array में कहाँ से copy शुरू करना है
            destination	जिस array में data copy करना है
            destinationPos	Destination array में कहाँ से data रखना है
            length	कितने elements copy करने हैं
         */

        System.arraycopy(ArNum1, 0, mergedArray, 0, ArNum1.length);
        System.arraycopy(ArNum2, 0, mergedArray, ArNum1.length, ArNum2.length);

//        System.out.println(mergedArray);
        return mergedArray;

    }

    public static int medianNumInArray(int[] arr){
        int[] sortedArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sortedArr);

        int arrLength = sortedArr.length;
        int midNum = arrLength/2;

        if (arrLength % 2 == 1){
            return sortedArr[midNum];
        }else {
            return ((sortedArr[midNum] + sortedArr[midNum-1]) / 2);
        }

    }


}
