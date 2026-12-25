interface money
{
    void money(int amount);
}
interface payment extends money
{
    void payment(int amount);
}
interface reward extends payment
{
    void reward();
}
class wallet implements reward
{
    int amount=5000;
    int reward=0;

    public void money(int amount)
    {
       this.amount=this.amount+amount;
       System.out.println(amount+":credited");
    }

    public void payment(int amount)
    {
        if(this.amount>=amount)
        {
            if(amount>=100)
            {
                reward=reward+amount/100;
            }
            this.amount=this.amount-amount;
            System.out.println(amount+":debited");
        }
        else
        {
            System.out.println("invalid balance");
        }
    }

    public void reward()
    {
        System.out.println(reward+":points");
    }
}
class Main{
    public static void main(String[]args)
    {
        wallet w1=new wallet();
        w1.money(5000);
        w1.payment(2000);
        w1.payment(100);
        w1.reward();
    }
}