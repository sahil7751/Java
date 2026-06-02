import java.util.*;
public class Loops {
    public static void main(String[] args){
        // write a code for tables of a no. given by the user.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to generate table:");
        int sum = 0;
        int num = sc.nextInt();
        for (int i = 1; i <= 10 ; i++) { 
            System.out.println(num + " X " + i + " = " +(sum + num));
            sum = sum + num;
        }

        //Print sum of first n natural no.
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int sums = 0;
        for(int i = 0; i <= number; i++){
            sums = sums + i;
        }
        System.out.println(sums);

       
    }
}
