class bank{
    int accno;
    int bal;
    bank(int accno,int bal)
    {
        this.accno=accno;
        this.bal=bal;
    }

    void withdraw(int amount)
    {
       System.out.println(accno+":"+bal);
    }
}
class save extends bank{
    int min;
    int amount;
    save(int accno,int bal)
    {
        super(accno,bal);
        this.amount=amount;
        this.min=5000;
    }

    void withdraw(int amount)
    {
        this.amount=amount;
        if(amount>(bal-min))
        {
            super.withdraw(amount);
            System.out.println("invalid balance");
        }
        else
        {
            super.withdraw(amount);
            System.out.println("withraw success ,balance:"+(bal-amount));
        }
    }
}
class Main{
    public static void main(String[]args)
    {
        bank b1=new save(2007,50000);
        b1.withdraw(10000);
    }
}