import java.util.Arrays;
import java.util.Scanner;

public class Array {
    public static void main(String[] args){
        // int[] marks = new int[3];
        // marks[0] = 90;
        // marks[1] = 80;
        // marks[2] = 70;

        // second way
        int marks[] = {90,80,97};

        for(int i=0;i<3;i++){
            System.out.println(marks[i]);   
        }

        // take an array as an input,
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int num[] = new int[size];
        // input array
        System.out.println("Enter array one by one ,");
        for (int i = 0; i < size; i++) {
            num[i] = sc.nextInt();
        }
        System.out.print("Enter the num you want to find: ");
        int x = sc.nextInt();
        for (int i = 0; i < size; i++) {
            if (num[i] == x) {
                System.out.println("x found at index "+ i);
            }else{
                System.out.println("num entered does not exist!");
            }
        } 

        // 2D Array
        System.out.print("Enter no of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter no of cols: ");
        int cols = sc.nextInt();
        
        int numbers[][] = new int[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(numbers[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("enter rows: ");
        // int rows = sc.nextInt();
        System.out.print("enter cols: ");
        // int cols = sc.nextInt();

        // int[][] numbers = new int[rows][cols];
        // input
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                numbers[i][j] = sc.nextInt();
            }
        }
        System.out.print("enter a number x: ");
        // int x = sc.nextInt();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (x == numbers[i][j]) {
                    System.out.println("[" + i + "] [" + j + "]");
                }
            }
        }

        //  Shortcut to sort array.
        int[] arr = {1, 2, 4, 6, 7, 5};
        
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
