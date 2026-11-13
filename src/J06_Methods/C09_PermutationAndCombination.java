package J06_Methods;

import java.sql.SQLOutput;
import java.util.Scanner;

public class C09_PermutationAndCombination {
    public static int fact(int x){
        int factorial = 1;
        for(int i = 1; i <= x; i++){
            factorial = factorial * i;
        }
        return factorial;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter r: ");
        int r = sc.nextInt();

        if (n < 0 || r < 0 || r > n) {
            System.out.println("Invalid input!");
        }
        else {
            int nPr = fact(n)/fact(n-r);
            int nCr = fact(n)/(fact(r)*fact(n-r));

            System.out.println("Permutation: "+nPr);
            System.out.println("Combination: "+nCr);
        }

    }
}
/*
Permutation Formula - nPr = n!/(n-r)!
Combination Formula - nCr = n!/r!(n-r)!
 */
/*
    fact() is a helper method that calculates
    the factorial of a given number and returns it.

    Instead of writing the factorial logic again and again,
    we simply call this method whenever we need n!, r!,
    or (n-r)!.
*/
