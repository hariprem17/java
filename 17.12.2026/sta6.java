class eboard{
    static double price=5.50;
    int cnum;
    int unit;
    eboard(int cnum,int unit)
    {
        this.cnum=cnum;
        this.unit=unit;
    }

    static void eb(double price)
    {
        eboard.price=price;
    }

    void calculate()
    {
        double total=unit*price;
        System.out.println(cnum+":"+unit+":"+total);
    }
}
class Main{
    public static void main(String[]args)
    {
        eboard c1=new eboard(1,200);
        eboard c2=new eboard(2,350);
        c1.calculate();
        c2.calculate();
        eboard.eb(6.0);
        c1.calculate();
        c2.calculate();
    }
}