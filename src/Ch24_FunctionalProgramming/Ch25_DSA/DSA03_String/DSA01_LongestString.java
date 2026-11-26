package Ch24_FunctionalProgramming.Ch25_DSA.DSA03_String;

import java.util.*;

public class DSA01_LongestString {

    static void main(String[] args) {

        longestSubstring("abcdefghijklkkkkkkkkkk");

    }

    public static int longestSubstring(String string) {
//        Scanner input  = new Scanner(System.in);
//        System.out.println("Enter the String : ");
        String userInputString = string;
//        String userInputString = input.nextLine();

            if (userInputString == null || userInputString.isEmpty()){
                return 0;
            }

        int maxLength = userInputString.length();
        int left = 0;

        Set<Character> subStrSeen = new HashSet<>();

            for (int i = 0; i < maxLength; i++) {
                System.out.printf("\n userInput :  %c \n",userInputString.charAt(i));
                char ch = userInputString.charAt(i);
                if (!subStrSeen.contains(ch)){
                    subStrSeen.add(ch);
                }else {
                    break;
                }
            }

        for (char c : subStrSeen){
            System.out.printf("\n for loop c %c", c);
        }

            return 1;
    }



}
