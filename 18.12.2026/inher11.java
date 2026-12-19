class shape{
    String name;

    shape(String name)
    {
        this.name=name;
    }

    void area(int area)
    {
        System.out.println(area);
    }
}
class circle extends shape{
    final int pi;
    int r;
    circle(String name,int r)
    {
        this.r=r;
        this.pi=3.14;
    }

    void calculate()
    {
        int area=pi*r*r;
        super.area(area);
    }
}
class rec extends shape{
    int l,b;
    rec(int l, int b)
    {
        this.l=l;
        this.b=b;
    }

    void calculate()
    {
        int area=l*b;
        super.area(area);
    }
}
class tri extends shape{
    int b,h;
    tri(int b,int h)
    {
        this.b=b;
        this.h=h;
    }

    void calculate()
    {
        int area=(b*h)/(1/2);
        super.area(area);
    }
}
class Main{
    public static void main(String[]args)
    {
        tri t=new tri(5,6);
        t.calculate();
        rec r=new rec(3,4);
        r.calculate();
        circle c=new circle(5);
        c.calculate();
    }
}