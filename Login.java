//login system given three attempts to enter correct password if failed to enter correct password then print "Account locked" and exit the program
import java.util.*;
public class Login{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int password=123456;
        int attempts=3;
        while(attempts>0){
            System.out.println("Enter password:");
            int input=sc.nextInt();
            if(input==password){
                System.out.println("Login successful!");
                break;
            }else{
                attempts--;
                if(attempts==0){
                    System.out.println("Account locked!");
                }else{
                    System.out.println("Incorrect password. Try again.");
                }
            }
        }
        sc.close();
    }
}