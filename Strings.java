import java.util.*;
public class Strings {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name1 = sc.nextLine();
        System.out.println("Your name is : "+name1);

        String name2 = "Sahil";
        if(name2.compareTo(name1) == 0){
            System.out.println("Both are same");
        }else{
            System.out.println("Both are differnt");
        }

        // StringBuilder

        StringBuilder sb = new StringBuilder("Tonny");
        System.out.println(sb);

        //print char at 0
        System.out.println(sb.charAt(0));

        // set char at 0
        sb.setCharAt(0, 'P');
        System.out.println(sb);
        
        // to insert
        sb.insert(0, 'S');
        System.out.println(sb);
        
        //delete
        sb.delete(2, 4);
        System.out.println(sb);
        
        // to add in last 
        sb.append('z');
        System.out.println(sb);
        
        sb.reverse();
        System.out.println(sb);
    }
}
