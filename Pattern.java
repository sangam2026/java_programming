// pattern for solid rectangle 

// public class Pattern{
//     public static void main(String [] args){
//         int n=4;
//         int m=5;
// for (int i = 1; i<=n; i++){
//     for (int j = 1; j<=m; j++){
//         System.out.print("* ");
//     }
// System.out.println();
// }
// }
// }

//hollow rectangle pattern 
// public class Pattern{
//     public static void main(String [] args){
//         int n=4;
//         int m=5;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=m;j++){
//                 if(i==1 || i==n || j==1 || j==m){
//                     System.out.print("* ");
//                 }else{
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

//RIGHT ANGLE TRIANGLE pattern
// public class Pattern{
//     public static void main(String [] args){
//         int n=4;
//         for( int i =1; i<=n ; i++){
//             for(int j=1; j<=i;j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

// reverse right traingle pattern 
// public class Pattern{
//     public static void main(String [] args){
//         int n=4;
//         for( int i = n;i>=1;i--){
//             for(int j=1;j<=i;j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

// Inverted half pyramid pattern
//  public class Pattern{
//     public static void main(String [] args){
//         int n=4;
//         for( int i = n;i>=1;i--){
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" ");
//             }
//             for(int k=1;k<=i;k++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

// Inverted half pyramid pattern with numbers
// public class Pattern{
//     public static void main(String [] args){
//         int n=5;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(j + " ");
//             }
//         System.out.println();
//         }

//     }
// }

//inverted half pyramid pattern with numbers
// public class Pattern{
//     public static void main(String [] args){
//         int n=5;
//         for(int i=n;i>=1;i--){
//             for(int j=1;j<=n-i+1;j++){
//                 System.out.print(j + " ");
//             }
//         System.out.println();
//         }

//     }
// }

//print a given name using function 
// import java.util.*;
// public class Pattern{
//     public static void printmyName(String name){
//         System.out.println(name);
//     }
//     public static void main(String [] args){
//         Scanner sc=new Scanner(System.in) ; 
//         System.out.println("Enter name:");
//          String name=sc.next();
//         printmyName(name);
//         sc.close();
    
//     } 
// }

//make a function to add two number and print their sum 
// import java.util.*;
// public class Pattern{
//     public static int Calculatesum(int a,int b){
//         int sum = a+b;
//         return sum;
//     }
//     public static void main(String [] args){
//         Scanner sc=new Scanner(System.in) ; 
//         System.out.println("Enter first number:");
//          int a=sc.nextInt();
//         System.out.println("Enter second number:");
//          int b=sc.nextInt();
//         int sum = Calculatesum(a,b);
//         System.out.println(sum);
//         sc.close();
    
//     } 
// }

//make a function and print their product of two numbers
// import java.util.*;
// public class Pattern{
//     public static int Calculateproduct(int a,int b){
//         int product = a*b;
//         return product;
//     }
//     public static void main(String [] args){
//         Scanner sc=new Scanner(System.in) ; 
//         System.out.println("Enter first number:");
//          int a=sc.nextInt();
//         System.out.println("Enter second number:");
//          int b=sc.nextInt();
//         int product = Calculateproduct(a,b);
//         System.out.println(product);
//         sc.close();
    
//     } 
// }

//find factorial of number
// import java.util.*;
// public class Pattern{
//     public static void factorial(int n){
//         int factorial=1;
//         for(int i=n;i>=1;i--){
//             factorial=factorial*i;
//         }
//         System.out.println(factorial);
//         return;
//     }
//     public static void main(String [] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter number:");
//         int n=sc.nextInt();
//         factorial(n);
//         sc.close();
//     }
// }

