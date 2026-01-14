package com.mycompany.linearrecursion;

import java.util.Scanner;

public class LinearRecursion {

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        else {
            return n * factorial(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to compute the factorial: ");
        int num = sc.nextInt();
        int result = factorial(num);
        System.out.println("The factorial of " + num + " is " + result);
        sc.close();
    }
}
