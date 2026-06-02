import java.util.*;
public class functions {
    // public static int calculator(int a,int b){
    //     return a+b;
    // }

    // make a function to multiply 2 num and return product.
    // public static int multiplication(int x , int y){
    //     return x * y;
    // }

    // make a func for finding factorial of n.
    // public static void factorial(int n){
    //     if (n < 0){
    //         System.out.println("Invalid Number");
    //         return;
    //     }
    //     int fact = 1;
    //     for(int i = n; i >= 1; i--){
    //         fact = fact * i;
    //     }
    //     System.out.println(fact);
    // }

    //	Make a function to check if a given number n is even or not.
    public static void evenOrNot(int n){
            if(n % 2 == 0){ // even
                System.out.println(n + " is even number.");
            } else{ // odd
                System.out.println(n + " is not a even number.");
            }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int sum = calculator(a,b);
        // System.out.println("Sum of a and b is: "+sum);

        // multiply 2 nums
        // int x = sc.nextInt();
        // int y = sc.nextInt();
        // int mul = multiplication(x, y);
        // System.out.println("Multiplication of x and y is: "+mul);
        
        // factorial of n.
        int n = sc.nextInt();    
        // factorial(n);

        // 2.	Make a function to check if a given number n is even or not.
        evenOrNot(n);
        

    }
}
