class bank{
    private String name;
    private int accno;
    private int bal;
    bank(String name,int accno,int bal)
    {
        this.name=name;
        this.accno=accno;
        this.bal=bal;
    }

    public void get()
    {
        System.out.println(name+":"+accno+":"+bal);
    }

    public void deposit(int amount)
    {
        if(amount<0)
        {
            System.out.println("invalid amount");
        }
        else{
        bal=bal+amount;
        System.out.println(bal);
        }
    }

    public void withdraw(int amount)
    {
        if(amount>bal || amount<0 ||bal-amount==0)
        {
            System.out.println("invalid amount");
        }
        else
        {
            bal=bal-amount;
            System.out.println(bal);
        }
    }
}

class Main{
    public static void main(String[]args)
    {
        bank b1=new bank("hari",60,40000);
        b1.get();
        b1.deposit(3000);
        b1.get();
        b1.withdraw(2000);
        b1.get();
        b1.withdraw(42000);
        b1.get();

    }
}