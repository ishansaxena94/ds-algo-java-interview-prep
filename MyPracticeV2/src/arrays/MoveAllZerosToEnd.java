package arrays;

public class MoveAllZerosToEnd {

    // gfg
    static void pushZerosToEnd(int[] arr) {

        // Pointer to track the position
        // for next non-zero element
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            // If the current element is non-zero
            if (arr[i] != 0) {

                // Swap the current element with
                // the 0 at index 'count'
                int temp = arr[i];
                arr[i] = arr[count];
                arr[count] = temp;

                // Move 'count' pointer to
                // the next position
                count++;
            }
        }
    }

    // mine
    static void pushZerosToEnd2(int[] arr) {

        if (arr == null || arr.length == 0) {
            return;
        }

        int zeroIndex = 0, numIndex = 0;
        int temp;

        while (numIndex < arr.length - 1) {

            while (zeroIndex < arr.length - 1 && arr[zeroIndex] != 0){
                zeroIndex++;
            }

            numIndex = zeroIndex;

            while (numIndex < arr.length - 1 && arr[numIndex] == 0) {
                numIndex++;
            }

            // Swap
            temp = arr[zeroIndex];
            arr[zeroIndex] = arr[numIndex];
            arr[numIndex] = temp;

            numIndex++;
        }
    }

    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 0, 4, 3, 0, 5, 0};
        pushZerosToEnd(arr);
        printArray(arr);

        arr = new int[]{1, 2, 0, 0, 4, 0, 3, 0, 0, 5, 0};
        pushZerosToEnd(arr);
        printArray(arr);

        arr = new int[]{0, 1, 2, 0, 4, 3, 0, 5, 0};
        pushZerosToEnd(arr);
        printArray(arr);

        arr = new int[]{1, 2, 3, 4, 8};
        pushZerosToEnd(arr);
        printArray(arr);
    }


}
