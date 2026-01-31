// // import java.util.Scanner;

// // public class practice {
// //     public static void main(String[] args) {
// //         Scanner sc = new Scanner(System.in);

// //         // User se array size input lo
// //         System.out.print("Enter number of elements: ");
// //         int n = sc.nextInt();

// //         int[] arr = new int[n]; // array create karo

// //         // Array ke elements input lo
// //         System.out.println("Enter " + n + " numbers:");
// //         for(int i = 0; i < n; i++) {
// //             arr[i] = sc.nextInt();
// //         }

// //         // Sum calculate karo
// //         int sum = 0;
// //         for(int i = 0; i < n; i++) {
// //             sum += arr[i];
// //         }

// //         // Average calculate karo
// //         double average = (double) sum / n;

// //         // Result print karo
// //         System.out.println("Sum = " + sum);
// //         System.out.println("Average = " + average);

// //         sc.close();
// //     }
// // }

// // element lena hai .  array me convert karna hai . uss array me  element ko accss karna hai . sum and 

// import java.util.*;
// public class practice {
//   public static void main(String args[]){
//     Scanner sc = new Scanner(System.in);
//     System.out.print("Enter number  of element: ");
//     int n = sc.nextInt();

//     int [] arr = new int [n];
//     System.out.println("Enter " + n + "numbers: ");

//     for(int i=0; i<n; i++){
//       arr[i] = sc.nextInt();
//     }

//     int  sum = 0;
//     for(int i=0; i<n; i++){
//       sum = sum + arr[i];
//     }
//     float  average = (float) sum / n;
//     // int averagge  = sum / n;

//     System.out.println( "Sum is = " +  sum);
//     System.out.println("average " + average);
//   }
// }

import java.util.*;

public static void main(String args[]) {
  Scanner sc = new Scanner(System.in);
  System.out.print("enter your number element: ");
  int n = sc.nextInt();

  int arr[] = new int[n];

  System.out.println("enter your " + n + " element");
  for (int i = 0; i < n; i++) {
    arr[i] = sc.nextInt();
  }

  int sum = 0;
  for (int i = 0; i < n; i++) {
    sum = sum + arr[i];
  }

  double ave = (double) sum / n;

  System.out.println("your sum " + sum);
  System.out.println("your average " + ave);

}