package arrays;

import java.util.Arrays;

public class PlusOne {

    static int[] addOne(int[] arr) {

        if (arr == null || arr.length == 0) {
            return new int[]{0};
        }

        int remainder = 0;
        int sum = arr[arr.length - 1] + 1;
        int carry = 0;

        if (sum < 10) {
            arr[arr.length-1] = sum;
            return arr;
        }

        carry = 1;
        for(int i = arr.length - 1; i >= 0; i--) {

            sum = arr[i] + carry;
            carry = sum / 10;
            remainder = sum % 10;

            arr[i] = remainder;

            if (i == 0 && carry == 1) {
                int[] arr2 = new int[arr.length + 1];

                // Copy Array
                for(int j = arr.length - 1; j >= 0; j--) {
                    arr2[j+1] = arr[j];
                }

                arr2[0] =  carry;
                arr = arr2;
            }

        }

        return arr;
    }

    private static void printArray(int[] res) {
        for(int i : res) {
            System.out.print(i);
        }

        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 5};
        int[] res = addOne(arr);
        printArray(res);

        arr = new int[]{9, 9, 9};
        res = addOne(arr);
        printArray(res);

        arr = new int[]{1};
        res = addOne(arr);
        printArray(res);
    }

}
