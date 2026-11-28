package searching;

public class BinarySearch {

    static void binarySearch(int[] arr, int num) {

        if (arr == null || arr.length == 0) {
            return;
        }

        boolean found = false;
        int start = 0;
        int end = arr.length-1;
        int mid;

        while (start <= end) {
            mid = (start + end) / 2;
            //System.out.printf("Start=%s, End=%s, Mid=%s%n", start, end, mid);

            if (arr[mid] == num) {
                System.out.println("Found: " + num + " at position: " + (mid + 1));
                found = true;
                break;
            }

            if (arr[mid] > num) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

            //System.out.printf("Updated Start=%s, End=%s, Mid=%s%n", start, end, mid);
        }

        if (!found) {
            System.out.println("Number " + num + " not found in given array");
        }

    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        // Positive Test case
        binarySearch(arr, 5);
        binarySearch(arr, 1);
        binarySearch(arr, 10);

        // Negative Tests Cases
        binarySearch(arr, 0);
        binarySearch(arr, 11);
        binarySearch(arr, -1);
        binarySearch(arr, 100);

        // Edge Test Case
        binarySearch(null, 5);
        binarySearch(new int[]{}, 5);

    }
}
