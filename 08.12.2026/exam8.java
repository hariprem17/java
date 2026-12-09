import java.util.Scanner;
class Main{
    int a;
    int meter;
    int cm;
    Main(int a)
    {
        this.a=a;
    }

    void calculate()
    {
        meter=a*1000;
        cm=a*1000*100;
    }

    void display()
    {
        System.out.println(meter+"m");
        System.out.println(cm+"cm");
    }
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        Main obj=new Main(a);
        obj.calculate();
        obj.display();
    }
}