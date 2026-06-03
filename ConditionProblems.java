import java.util.Scanner;

public class ConditionProblems {
    public static void main(String[] args) {

        // find the largest no. from n
        int n = 1234546645;
        int m = 0;
        int temp = 0;

        while (n != 0) {
            m = n % 10;
            if (temp < m) {
                temp = m;
            }
            n /= 10;
        }
        System.out.println(temp);

        // fibonachi
        int num = 5;
        int a = 0;
        int b = 1;
        int c = 0;
        // int temp = 0;
        System.out.print(a + " ");

        for (int i = 0; i < num - 1; i++) {
            a = b;
            b = c;
            c = a + b;
            System.out.print(c + " ");
        }

        // Armsstrong (n = 123 => 1^3 + 2^3 + 3^3)
        int numb = 123;
        int LD = 0;
        int ans = 0;
        int length = 3;

        while (numb != 0) {
            LD = numb % 10;
            ans += Math.pow(LD, length);
            numb /= 10;
        }
        System.out.println();
        System.out.println(ans + " ");

        // 
        Scanner sc = new Scanner(System.in);
        int p1 = 30;
        int p2 = 0;
        
        do {
            p2 = sc.nextInt();
            if (p2 < p1 ) {
                System.out.println("Enter Bigger num.");
            }else if (p2 > p1){
                System.out.println("Enter Smaller num");
            }else{
                System.out.println("Same");
            }
        } while (p1 != p2);
    }
}

