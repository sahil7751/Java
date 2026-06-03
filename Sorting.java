import java.util.*;
@SuppressWarnings("unused")

public class Sorting {
    // function for printing array,
    public static void printArray(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    public static void main(String[] args){

        // Shortcut to sort array.
        int[] arr = { 1, 2, 4, 6, 7, 5 };
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        // bubble sort 
        for (int i = 0; i < arr.length -1; i++) {
            for (int j = 0; j < arr.length-i-1; j++) {
                if(arr[j] > arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] =arr[j+1];  // a = b
                    arr[j+1]= temp;  // b = a
                }
            }
        }
        printArray(arr);

        // selection sort
        for (int i = 0; i < arr.length; i++) {
            int smallest = i;
            for (int j = i + 1; j < arr.length; j++) {
                if(arr[smallest] > arr[j]){
                    smallest = j;
                }
            }
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }
        printArray(arr);

        // insertion sort
               for(int i=1; i<arr.length; i++) {
           int current = arr[i];
           int j = i - 1;
               while(j >= 0 && arr[j] > current) {
                   //Keep swapping
                   arr[j+1] = arr[j];
                   j--;
               }
           arr[j+1] = current;
       }
       printArray(arr);

    //    Quick sort.
       class Solution {
        // Function to perform quicksort
        public void quickSort(int[] arr, int low, int high) {
            // Base case
            if (low < high) {
                // Find pivot index
                int pivotIndex = partition(arr, low, high);

                // Sort left subarray
                quickSort(arr, low, pivotIndex - 1);

                // Sort right subarray
                quickSort(arr, pivotIndex + 1, high);
            }
        }

        // Function to partition array
        private int partition(int[] arr, int low, int high) {
            // Choose last element as pivot
            int pivot = arr[high];

            // Initialize i
            int i = low - 1;

            // Traverse from low to high-1
            for (int j = low; j < high; j++) {
                // If element <= pivot
                if (arr[j] <= pivot) {
                    // Increment i and swap
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

            // Place pivot in correct position
            int temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;

            // Return pivot index
            return i + 1;
        }
    }

            // Input array
            int[] arr1 = { 10, 7, 8, 9, 1, 5 };

            // Create object
            Solution sol = new Solution();

            // Call quickSort
            sol.quickSort(arr1, 0, arr1.length - 1);

            // Print sorted array
            for (int num : arr1)
                System.out.print(num + " ");
        

    }
}
