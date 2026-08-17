//average and toatl marks  of 3 subjects and give garde based on marks 
import java.util.*;
public class Demo{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of 3 subjects:");
        int sub1 = sc.nextInt(); 
        int sub2= sc.nextInt();
        int sub3=sc.nextInt();
        int total=sub1+sub2+sub3;
        float average=total/3;
        System.out.println("Total marks:"+total);
        System.out.println("Average marks:"+average);
        if(average>=90){
            System.out.println("Grade: A");
        }
        else if(average>=80 && average<90){
            System.out.println("Grade: B");
        }
        else if(average>=70 && average<80){
            System.out.println("Grade: C");
        }
        else if(average>=60 && average<70){
            System.out.println("Grade: D");
        }
        else{
            System.out.println("Grade: F");
        }
        sc.close();
    }
}

