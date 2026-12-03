class Main{
    int a,b;
    double c,d;

    Main(int a,int b)
    {
        this.a=a;
        this.b=b;
    }
    Main(double c,double d)
    {
        this.c=c;
        this.d=d;
    }
    void display1()
    {
    System.out.println(a);
    System.out.println(b);
    }
    
    void display2()
    {
    System.out.println(c);
    System.out.println(d);
    }
    

public static void main(String[]args)
{
    Main obj1=new Main(2,3);
    Main obj2=new Main(100.0,100.0);
    obj1.display1();
    obj2.display2();
}
}