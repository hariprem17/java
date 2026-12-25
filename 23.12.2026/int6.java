interface deposit
{
    void deposit(int amount);
}
interface withdraw
{
    void withdraw(int amount);
}
interface transaction
{
    void transaction();
}
class account implements deposit,withdraw,transaction
{   
    int amount1=3000;
    String []a=new String[100];
    static int i=0;
    public void deposit(int amount)
    {
        amount1=amount1+amount;
        System.out.println("amount deposits:"+amount+" balance:"+amount1);
        a[i]=amount+":deposit:"+amount1+":balance";
        i++;
    }
    public void withdraw(int amount)
    {
        amount1=amount1-amount;
        System.out.println("amount withdraw:"+amount+" balance:"+amount1);
        a[i]=amount+":withdraw:"+amount1+":balance";
        i++;
    }
    public void transaction()
    {
       for(int j=0;j<i;j++)
       {
        System.out.println(a[j]);
       }
    }
}
class Main{
    public static void main(String[]args)
    {
        account a1=new account();
        a1.deposit(1000);
        a1.withdraw(2000);
        a1.deposit(5000);
        a1.deposit(9000);
        a1.withdraw(5000);
        a1.deposit(5000);
        a1.transaction();
    }
}