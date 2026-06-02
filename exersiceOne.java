import java.util.*;

public class exersiceOne{
    // 1.	Enter 3 numbers from the user & make a function to print their average.
    public static void numAvg(int a, int b ,int c){
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            sum = a + b + c;
        }
        System.out.println(sum/3);
    }

    // 2.	Write a function to print the sum of all odd numbers from 1 to n.
    public static void oddSum(int n){
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if(i%2 != 0){ // odd
                sum += i;
            }
        }
        System.out.println(sum);
    }

    // 3. Write a function which takes in 2 numbers and returns the greater of those two.
    public static void greaterNum(int a, int b){
        if(a > b){
            System.out.println(a +" is the Greater number.");
        }else if(b > a){
            System.out.println(b +" is the Greater number.");
        }else{
            System.out.println("Both are equal.");
        }
    }

    // 4. Write a function that takes in the radius as input and returns the circumference of a circle.
    public static void circumference(Double r){ 
        System.out.println(2 * 3.141 * r);
    }

// 7.	Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered. 
// 8.	Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to the power of another i.e. xn.
    public static void powerOf(int a , int n) {
        int pow = 1;
        for (int i = 0; i < n; i++) {
            pow = pow * a;
        }
        System.out.println(pow);
    }



// 9.	Write a function that calculates the Greatest Common Divisor of 2 numbers. (BONUS)
// 10.	Write a program to print Fibonacci series of n terms where n is input by user : 0 1 1 2 3 5 8 13 21 ..... 
//      In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.

    @SuppressWarnings("resource")
    public static void main(String[] args){
        // 1. Enter 3 numbers from the user & make a function to print their average.
        Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int c = sc.nextInt();
        // numAvg(a, b, c);

        // 2. Write a function to print the sum of all odd numbers from 1 to n.
        // int n = sc.nextInt();
        // oddSum(n);

        // 3. Write a function which takes in 2 numbers and returns the greater of those two.
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // greaterNum(a, b);

        // 4. Write a function that takes in the radius as input and returns the circumference of a circle.
        // int r = sc.nextInt();
        // circumference(r);

        // 7.	Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered. 





        // 8.	Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to the power of another i.e. xn.
        int a = sc.nextInt();
        int n = sc.nextInt();
        powerOf(a, n);



        // 9.	Write a function that calculates the Greatest Common Divisor of 2 numbers. (BONUS)
        // 10.	Write a program to print Fibonacci series of n terms where n is input by user : 0 1 1 2 3 5 8 13 21 ..... 
        //      In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.

    }
}