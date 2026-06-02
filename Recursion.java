public class Recursion {
    public static void printNumb(int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        printNumb(n-1);
    }

    public static void printNum(int n){
        if(n == 6){
            return;
        }
        System.out.println(n);
        printNum(n+1);
    }

    // print sum of frist n natural numbers.
    public static void printSum(int i,int n,int sum){
        if(i == n){
            sum += i;
            System.out.println(sum);
            return;
        }
        sum += i;
        printSum(i+1, n, sum);
    }

    // print factorial of n .      (n * (n-1) * (n-2) * ...)
    public static int printFactorial(int n){
        if(n == 1 || n == 0){
            return 1;
        }
        int fact_nm1 = printFactorial(n-1);
        int fact = n * fact_nm1;
        System.out.println(n);  
        return fact;
    }

    // print fibonacci seq till n.
    public static void printFibonacci(int a, int b, int n){
        if(n == 0){
            return;
        }
        int c = a+b;
        System.out.println(c);
        printFibonacci(b, c, n-1);
    }

    // print all permutations of a string. a b c
    public static void printPermutation(String str, String permutation) {
        if(str.length()==0){
            System.out.println(permutation);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char currChar = str.charAt(i);
            String newStr = str.substring(0 , i) + str.substring(i+1);
            printPermutation(newStr, permutation + currChar);
        }
    }

    // count otal paths in a matrix moves from (0,0) to (n,m) -[it can only move right and down]
    public static int countPaths(int i, int j, int n, int m) {
        if(i == n || j == m){
            return 0;
        }
        if(i == n-1 && j == m-1){
            return 1;
        }

        int downPath = countPaths(i+1, j, n, m);
        int rightPath = countPaths(i, j+1, n, m);
        return downPath + rightPath;
    }

    // find no. of ways to place tiles of size 1xm in a floor of size nxm.
    public static int placeTiles(int n, int m) {
        if(n == m){
            return 2;
        }
        if(n < m){
            return 1;
        }
        int verticalTiles = placeTiles(n-m, m);
        int horizontalTiles = placeTiles(n-1, m);
        return verticalTiles + horizontalTiles;
    }

    public static void main(String[] args){
        // int n=5;
        // int ans = printFactorial(n);
        // System.out.println(ans);

        // print fibonacci seq till n.
        int a = 0;
        int b = 1;
        // int n = 7;
        System.out.println(a);
        System.out.println(b);
        // printFibonacci(a, b, n-2);

        // print all permutations of a string. a b c
        String str = "abc";
        printPermutation(str, "");

        // count otal paths in a matrix moves from (0,0) to (n,m) -[it can only move right and down]
        // int n = 3;
        // int m = 3;
        // int totalPaths =  countPaths(0, 0, n, m);
        // System.out.println(totalPaths);

        // place tiles of size 1xm in a floor of size nxm
        int n = 4, m = 2;
        System.out.println(placeTiles(n, m));
    }
}
