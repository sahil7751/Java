public class ArrayProblems {
    public static void main(String[] args) {
        // Q1. Given an array, we have to find the largest element in the array.

        int[] arr = { 8, 10, 5, 7, 9 };
        int n = arr.length;
        int temp = arr[0];
        for (int i = 0; i < n - 1; i++) {
            if (arr[i + 1] > temp) {
                temp = arr[i + 1];
            }

        }
        int fn = temp;
        System.out.println(fn);

        

    }
}

