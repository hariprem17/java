interface pay
{
    void pay();
}
class developer implements pay
{
    int amount=200000;
    int rate;
    developer(int rate)
    {
        this.rate=rate;
    }
    public void pay()
    {
        if(rate>=4 && rate<=5)
        {
            amount=amount+((amount*20)/100);
            System.out.println(amount);
        }
        else if(rate<4 && rate>0)
        {
            amount=amount+((amount*5)/100);
            System.out.println(amount);
        }
        else
        {
            System.out.println("invalid rate");
        }
    }
}
class sales implements pay
{
    int amount=200000;
    int sale;
    sales(int sale)
    {
        this.sale=sale;
    }

    public void pay()
    {
        if(sale>100000)
        {
            amount=amount+((amount*10)/100);
            System.out.println(amount);
        }
        else if(sale<100000 &&sale>0)
        {
            System.out.println(amount);
        }
        else if(sale<0)
        {
            System.out.println("invalid salesamount");
        }
    }
}
class Main{
    public static void main(String[]args)
    {
        developer d1=new developer(4);
        d1.pay();
        sales s1=new sales(150000);
        s1.pay();
    }
}