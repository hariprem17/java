abstract class payment
{
     abstract void pay(); 
}
class upi extends payment
{
    void pay()
    {
        System.out.println("upi payment");
    }
}
class card extends payment
{
    void pay()
    {
        System.out.println("card payment");
    }
}
class net extends payment
{
    void pay()
    {
        System.out.println("net banking");
    }
}
class Main
{
    public static void main(String[]args)
    {
        payment p1=new upi();
        p1.pay();
        payment p2=new card();
        p2.pay();
        payment p3=new net();
        p3.pay();
    }
}