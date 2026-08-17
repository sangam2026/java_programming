// command line 
public class New{
    public static void main(String [] args){
        System.out.println("Sangam Chaudhary");
         System.out.println("Arguments received : "+ args.length);

    if (args.length==0){
        System.out.println("BCA 2nd year");
        return;
    }
    for (int i=0;i<args.length;i++){
        System.out.println("args[" + i + "]=" + args[i]);
    }
    String service = args[0];
    int port = Integer.parseInt(args[1]);
    System.out.println("Pinging "+service + "on port"+port+"...ok");
    }
}

