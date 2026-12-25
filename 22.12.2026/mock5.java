import java.util.Scanner;
class Main{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        char op=sc.next().charAt(0);
        int a=10;
        int b=20;

        switch(op)
        {
            case '+':
                System.out.println(a+b);
            
            case '-':
                System.out.println(a-b);

            default:
                System.out.println("can find");
        }
    }
}