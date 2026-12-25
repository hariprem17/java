interface payment
{
    void payment();
}

interface delivery
{
    void delivery();
}

class upi implements payment
{
    public void payment()
    {
        System.out.println("paymrnt throgh upi");
    }
}
class card implements payment
{
    public void payment()
    {
        System.out.println("paymrnt throgh card");
    }
}
class cour implements delivery
{
    public void delivery()
    {
        System.out.println("delivery on cour");
    }
}
class order {
    payment p;
    delivery d;
    order(payment p,delivery d)
    {
        this.p=p;
        this.d=d;
    }

    void orderdetails()
    {
        p.payment();
        d.delivery();
    }
}
class door implements delivery
{
    public void delivery()
    {
        System.out.println("delivery in door");
    }
}
class Main{
    public static void main(String[]args)
    {
        payment p=new upi();
        delivery d=new cour();

        order o1=new order(p,d);
        o1.orderdetails();


    }
}