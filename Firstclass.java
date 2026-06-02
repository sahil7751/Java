import java.util.*;

class Firstclass{
   public static void main(String[] args){
      System.out.println("* * * *");

      Scanner sc = new Scanner(System.in);
      // String name = sc.next(); // next() if for a caracter only
      String name = sc.nextLine(); // next() if for a line 
      // there are more like, nextFloat() , nextInt(),..
      System.out.println(name);

      int a = sc.nextInt();
      int b = sc.nextInt();
      int sum = a + b;
      System.out.println(sum);
   }
}
