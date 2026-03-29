package PracticeApi.javaProgram;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeSet;

public class practice2 {

        public static void main (String[]args){
            // TODO Auto-generated method stub


            String input = "Iam working in laptop";

            char[] arr = input.toCharArray();
            char[] result = new char[arr.length];

            // Step 1: Mark spaces in result
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == ' ') {
                    result[i] = ' ';
                }
            }

            // Step 2: Fill characters in reverse order
            int j = arr.length - 1;

            for (int i = 0; i < arr.length; i++) {

                if (arr[i] != ' ') {

                    while (arr[j] == ' ') {
                        j--;
                    }

                    result[i] = arr[j];
                    j--;
                }
            }

            System.out.println(new String(result));

        }
}
