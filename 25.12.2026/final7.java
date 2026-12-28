class payment
{
    int amount;
    payment(int amount)
    {
        this.amount=amount;
    }
    final void confirm()
    {
        System.out.println("payment success:"+amount);
    }
}
class upi extends payment
{
     upi(int amount)
     {
        super(amount);
        super.confirm();
     }
}
class card extends payment
{
    card(int amount)
    {
        super(amount);
        super.confirm();
    }
}
class net extends payment
{
    net(int amount)
    {
        super(amount);
        super.confirm();
    }
}
class Main
{
    public static void main(String[]args)
    {
        upi p1=new upi(10000);
        net n1=new net(2000);
        card c1=new card(1000);
    }
}