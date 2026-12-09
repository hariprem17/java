import java.util.Scanner;
class Main{
    int biscuit=10;
    int icecream=40;
    int a,b,c,d;
    Main(int a,int b)
    {
        this.a=a;
        this.b=b;
    }

    void calculate()
    {
        c=a*biscuit;
        d=b*icecream;
    }

    void display()
    {
        System.out.println(c+d);
        
    }
    public static void main(String[] args) {
        
        
        Scanner sc=new Scanner(System.in);

        System.out.println("enter no.of biscuit :");
        int a=sc.nextInt();
        System.out.println("enter no.of icecream :");
        int b=sc.nextInt();

        Main obj=new Main(a,b);

        obj.calculate();
        obj.display();
        
    }
}