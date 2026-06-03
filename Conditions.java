
import java.util.*;

public class Conditions {
    public static void main(String[] args){
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);    

        System.out.print("Enter your age:");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("You can drive a vehical.");
        }else {
            System.out.println("Sorry, You can not drive a vehical.");
        }

        System.out.print("Enter a no. to check its odd or even:");
        int x = sc.nextInt() ;      
        if(x % 2 == 0){
            System.out.println("is an even number.");
        }else {
            System.out.println("is an odd number.");
        }

        //Switch
        System.out.print("Press 1 for Marathi,\nPress 2 for German,\nPress 3 for English.\n");
        int button = sc.nextInt();
        // if(button == 1){
        //     System.out.println("Namaskar!");
        // }else if (button == 2){
        //     System.out.println("Namaste!");
        // }else if (button == 3){
        //     System.out.println("Hello!");
        // }else {
        //     System.out.println("Please enter a valid number! ");
        // }

        // Instade of writing this we can use SWITCH and BREAK
        switch(button){
            case 1: System.out.println("Namaskar!");
            break;  // if we dont write break here then the unwanted code will also run.
            case 2: System.out.println("Hallo!");
            break;
            case 3: System.out.println("Hello!");
            break;
            default: System.out.println("Please enter a valid number!");
        }

        System.out.print("Enter first no. of the operation:");
        int a = sc.nextInt();
        System.out.print("Enter second no. of the operation:");
        int b = sc.nextInt();
        System.out.println("Press 1 for Addition,\nPress 2 for Substracion,\nPress 3 for Multiplication,\nPress 4 for Division,\nPress 5 for Modulo.\n");
        int operation = sc.nextInt();
        switch(operation){
            case 1:System.out.println("Addition is" + (a + b));
            break;
            case 2:System.out.println("Substration is " + (a - b));
            break;
            case 3:System.out.println("Multiplication is" + (a * b));
            break;
            case 4:System.out.println("Division is " + (a / b));
            break;
            case 5:System.out.println("Modulo is" + (a % b));
            break;
            default:System.out.println("Please enter a valid number!");
        }
    }
}
