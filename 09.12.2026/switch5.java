import java.util.Scanner;
class Main{
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in) ;
       
       System.out.println("Select category");
       System.out.println("1. Domestic");
       System.out.println("2. Commercial");
       System.out.println("3. Industrial");
       int n=sc.nextInt();

       switch(n){
        case 1:
            System.out.print("Enter Unit:");
            int unit1=sc.nextInt();
            int damount=unit1*3;
            System.out.println(damount);
            break;
        
        case 2:
            System.out.print("Enter Unit:");
            int unit2=sc.nextInt();
            int camount=unit2*5;
            System.out.println(camount);
            break;

        case 3:
            System.out.print("Enter Unit:");
            int unit3=sc.nextInt();
            int iamount=unit3*5;
            System.out.println(iamount);
            break;

        

       }
    }
}