/**
 * Problem: Q0.28 - Maximum of Three Numbers using Ternary
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c= sc. nextInt ();
      int max=a;
      if(b>max) 
         {
           max=b;
         }
      if(c>max)
      {
        max=c;
      }
      System. out. println (max);
    }
}
