abstract class payment{
    abstract void pay(double amount);
}
class upi extends payment
{
     double charges=1.2;
     void pay(double amount)
     {
        System.out.println("payment success:"+amount+" and debited with charges"+(amount+(amount*charges)/100));
     }
}
class card extends payment
{
    void pay(double amount)
    {
        System.out.println(amount+" is debited success");
    }
}
class Main{
    public static void main(String[]args)
    {
      payment p1=new upi();
      p1.pay(1200.0);
      payment p2=new card();
      p2.pay(5000.0);

    }
}