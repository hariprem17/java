class bank{
    String name;
    int balance;
    bank()
    {
        this.name="hari";
        this.balance=10000;
    }

    void deposit(int amount,bank obj1)
    {
        balance=this.balance+amount;
        System.out.println(balance);
    }
    public static void main(String[]args)
    {
        bank obj=new bank();
        obj.deposit(3000,obj);
    }
}