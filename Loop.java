// public class Loop{
//     public static void main(String[] args){
//         int sum=0;
//         int n=4;
//         for (int i=1; i<=n; i++){
//             sum=sum+i;
          
//         }
//           System.out.println("The sum is:"+sum);
//     }
// }

//even or odd 
// import java.util.*;
// public class Loop{
//     public static void main(String[] args){
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter number:");
//         int a=sc.nextInt();
//         if(a%2==0){
//             System.out.println("Number is even");
//         }else{
//             System.out.println("number is odd");
//         }
//         sc.close();
//     }
// }

//if else hour question 
// import java.util.*;
// public class Loop{
//     public static void main(String[] args){
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter hour:");
//         int hour=sc.nextInt();
//         if(hour>=0 && hour<12){
//             System.out.println("Good Morning");
//         }
//         else if(hour>=12 && hour <18){
//             System.out.println("Good afternoon");
//         }
//         else if(hour>=18 && hour <24){
//             System.out.println("Good evening");
//         }
//         else{
//             System.out.println("invalid hour");
//         }
//         sc.close();
//     }
// }

// //average,total marks,grade based on the marks with the progarm 
// public class Loop{
//     public static void main(String [] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter marks of 3 subjects:");
//         int sub1 = sc.nextInt(); 
//         int sub2= sc.nextInt();
//         int sub3=sc.nextInt();
//         int total=sub1+sub2+sub3;
//         float average=total/3;
//         System.out.println("Total marks of 3 subjects:"+total);
//         System.out.println("Average marks of 3 subjects:"+average);
//         if(average>=90){
//             System.out.println("Grade A");
//         }
//         else if(average>=90 && average<80){
//             System.out.println("Grade B ");
//         }
//         else if(average>=70 && average<60){
//             System.out.println("Grade C");
//         }
//         else if(average>=60 && average<50){
//             System.out.println("Grade D");
//         }
//         else{
//             System.out.println("fail");
//         }
//         sc.close();
//         }
//     }
