import java.util.*;
public class Variable{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 0 or 1:");
        int a=sc.nextInt();
        int b=1-a;
        System.out.println("The value is: "+b);
        sc.close();

    }
}