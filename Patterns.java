import java.util.*;
public class Patterns {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        /*  Print the following wholo rec.
            * * * * *
            *       *
            *       *
            * * * * *  (4 X 5)              */
    System.out.println("Problem no. 1");
        int n = 4;
        int m = 5;
        for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= m; j++) {
            if (i == 1 || j == 1 || i == n || j == m) {
            System.out.print("* ");
        } else {
            System.out.print("  ");
        }
        }
        System.out.println();
    }

    /*  Print the following 
       *         i=1 / j=1
       * *       i=2 / j=2
       * * *     i=3 / j=3
       * * * *   i=4 / j=4
    */
    System.out.println("Problem no. 2");
       for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= i; j++) {
            System.out.print("* ");
        }
        System.out.println();
       }
    
    /*  Print the Following:
        * * * *   i=1
        * * *     i=2
        * *       i=3
        *         i=4
     */
    System.out.println("Problem no. 3");
       for (int i = 0; i < n; i++) {
        for (int j = 0; j < n-i; j++) {
            System.out.print("* ");
        }
        System.out.println();
       }

    /* Print the following:   (i no of *, n-i no of spaces)
             *   i=1
           * *   i=2
         * * *   i=3
       * * * *   i=4
   */
       System.out.println("Problem no. 4");
       for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= n-i; j++) {
            System.out.print("  ");
        }
        for (int j = 1; j <= i; j++) {
            System.out.print("* ");
        }
            System.out.println();
       }

       /* Print the following:   (i no of *, n-i no of spaces)
        1            i=1
        1 2          i=2
        1 2 3        i=3
        1 2 3 4      i=4
        1 2 3 4 5    i=5 
   */
       System.out.println("Problem no. 5");
       for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= i; j++) {
            System.out.print(j+ " ");
        }
            System.out.println();
       }

    /*  Print following;
        1 2 3 4 5    i=0
        1 2 3 4      i=1
        1 2 3        i=2
        1 2          i=3
        1            i=4
    */
       System.out.println("Problem no. 6");
       for (int i = 0; i < m; i++) {
        for (int j = 1; j <= m - i; j++) {
            System.out.print(j+ " ");
        }
            System.out.println();
       }

    /*  Print the Following;
        1
        2 3
        4 5 6
        7 8 9 10
        11 12 13 14 15 
    */
       System.out.println("Problem no. 7");
       int sum = 1;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(sum + " ");
                sum++;
            }
            System.out.println();
        }

    /*  Print the Following;
        1
        0 1
        1 0 1
        0 1 0 1
        1 0 1 0 1
    */
       System.out.println("Problem no. 8");
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= i; j++) {
                int sumij =  i + j;
                if (sumij % 2 == 0) {
                    System.out.print("1 ");
                }else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }

    /*  Print the Butterfly 
        *             *    i=1  6 spaces  ((2*(n-i))
        * *         * *    i=2  4
        * * *     * * *    i=3  2
        * * * * * * * *    i=4  0
        * * * * * * * *    i=0  0
        * * *     * * *    i=1  2
        * *         * *    i=2  4
        *             *    i=3  6
    */
       System.out.println("Problem no. 9");
        for (int i = 1; i <= m; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            for (int j = 0; j < (2*(m-i)); j++) {
                System.out.print("  ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m-i; j++) {
                System.out.print("* ");
            }
            for (int j = 0; j < i*2 ; j++) {
                System.out.print("  ");
            }
            for (int j = 0; j < m-i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    /*  Print the following
                * * * * *  0 4
              * * * * *    1 3
            * * * * *      2 2
          * * * * *        3 1 
        * * * * *          4 0
    */
        System.out.println("Problem no. 10");
        for (int i = 1; i <= m; i++) {
            for (int j = 0; j < m-i ; j++) {
                System.out.print("  ");
            }
            for (int j = 0; j < m; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

            /*  Print the following
                * * * * *  0 4
              *       *    1 3
            *       *      2 2
          *       *        3 1 
        * * * * *          4 0
    */
        System.out.println("Problem no. 11");
        for (int i = 1; i <= m; i++) {
            for (int j = 0; j < m-i ; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= m; j++) {
                if(i==1 || i==m || j==1 || j==m){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

    /*  Print the number piramid
            1       i=1 4-spaces
           2 2      i=2 3
          3 3 3     i=3 2
         4 4 4 4    i=4 1 
        5 5 5 5 5   i=5 0
    */
        System.out.println("Problem no. 12");
        for(int i = 1; i <= m; i++){
            for(int j = 0; j < m-i; j++){
                System.out.print(" ");
            }
            for(int j = 0; j < i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }

    /*  Print the number piramid
            1           i=1 4-spaces
          2 1 2         i=2 3
        3 2 1 2 3       i=3 2
      4 3 2 1 2 3 4     i=4 1 
    5 4 3 2 1 2 3 4 5   i=5 0
    */
        System.out.println("Problem no. 13");
        for(int i = 1; i <= m; i++){
            for(int j = 0; j < m-i; j++){
                System.out.print("  ");
            }
            for(int j = 0; j < i; j++){
                System.out.print(i-j +" ");
            } 
            for (int j = 2; j <= i; j++) {
                System.out.print(j +" ");
            }
            System.out.println();
        }
        
        /*  Print the number piramid
                *         Stars 1   i=0
              * * *             3
            * * * * *           5
          * * * * * * *         7
            * * * * *           5
              * * *             3
                *               1
        */
            System.out.println("Problem no. 14");
            for(int i = 1; i <= n; i++){
                for (int j = 1; j <= n-i; j++) {
                    System.out.print("  ");
                }
                for (int j = 1; j <= 2*i-1; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }
            // lower half
            for(int i = n; i >= 1; i--){
                for (int j = 1; j <= n-i; j++) {
                    System.out.print("  ");
                }
                for (int j = 1; j <= 2*i-1; j++) {
                    System.out.print("* ");
                }
                System.out.println();
            }


    }
}
