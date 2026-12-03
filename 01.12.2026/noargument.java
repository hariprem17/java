import java.util.Scanner;
class Main{
    int x,n;
    Main(){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter x:");
     x=sc.nextInt();
    System.out.println("enter n:");
     n=sc.nextInt();  
    }

    void display()
    {
        int power=1;
        for(int i=1;i<=n;i++)
        {
            power=power*x;
            System.out.println(power);
        }
    }

    public static void main(String[]args)
    {
        Main obj=new Main();
        obj.display();
    }
}