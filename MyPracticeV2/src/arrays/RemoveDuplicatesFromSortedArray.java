package arrays;

public class RemoveDuplicatesFromSortedArray {

    public static int removeDuplicates(int[] arr) {

        if (arr == null || arr.length == 0) {
            return 0;
        }

        int index = 1;
        int i = 1;
        while (i < arr.length) {

            if (arr[i] != arr[i-1]) {
                arr[index++] = arr[i];
            }

            i++;
        }

        return index;
    }

    // Oct 22
    public static int removeDuplicatesV2(int[] arr) {

        if (arr == null || arr.length == 0) {
            return 0;
        }

        int index = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i-1] != arr[i]) {
                arr[index++] = arr[i];
            }
        }

        return index;
    }

    private static void printArray(int newSize, int[] arr) {
        for (int i = 0; i < newSize; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 4, 4, 4, 5, 5};
        int newSize = removeDuplicates(arr);
        printArray(newSize, arr);

        arr =  new int[]{1, 2, 2, 3, 4, 4, 4, 5, 5};
        newSize = removeDuplicatesV2(arr);
        printArray(newSize, arr);

        arr = new int[]{1, 1, 1, 2, 2, 3, 4, 4, 4, 5, 5, 7};
        newSize = removeDuplicates(arr);
        printArray(newSize, arr);

        arr = new int[]{1, 2, 3, 4, 5};
        newSize = removeDuplicates(arr);
        printArray(newSize, arr);

        arr = new int[]{1, 2, 3, 3, 4};
        newSize = removeDuplicates(arr);
        printArray(newSize, arr);

        arr = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 4};
        newSize = removeDuplicates(arr);
        printArray(newSize, arr);

    }

}
