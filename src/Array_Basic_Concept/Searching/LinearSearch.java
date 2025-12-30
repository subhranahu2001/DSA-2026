package Array_Basic_Concept.Searching;

import java.util.Arrays;
import java.util.Scanner;

public class LinearSearch {

    public static int linearSearch(String [] arr, String target) {

        // edge case
        if (arr.length == 0)
            return -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target))
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner((System.in));
        System.out.println("Enter the size of the array ");
        int n = sc.nextInt();
        String[] names  = new  String[n];
        System.out.println("Enter the elements of the array ");
        for (int i = 0; i < n; i++) {
            names[i] = sc.next();
        }
        System.out.println(Arrays.toString(names));
        System.out.println("Enter the element you want to search ");
        System.out.println(linearSearch(names,sc.next()));
    }

}
