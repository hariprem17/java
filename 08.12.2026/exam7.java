import java.util.Scanner;
class Main{
    int a;
    float hour;
    int min;
    Main(int a)
    {
        this.a=a;
    }

    void calculate()
    {
        hour=a/3600;
        min=a/60;
    }

    void display()
    {
        System.out.println(hour+"hour");
        System.out.println(min+"minutes");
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