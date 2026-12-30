package J07_Arrays;

import java.util.Scanner;

public class C08_ProductOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Array:");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter "+size+" elements:");
        for(int i = 0; i < size; i++){
            System.out.print("Enter element at "+i+" index:");
            arr[i] = sc.nextInt();
        }

        int product = 1;
        System.out.println("Product of Array:");
        for(int i = 0; i < size; i++){
            product = product * arr[i];
        }

        System.out.println(product);
    }
}
