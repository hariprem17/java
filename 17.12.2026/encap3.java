class bank{
    private int balance;

    void deposit(int amount)
    {
        balance=balance+amount;
    }

    void withdraw(int amount1)
    {
        if(amount1<=balance)
        {
        balance=balance-amount1;
        }
        else{
            System.out.printf("insufficent");
        }
    }

    void get()
    {
        System.out.println(balance);
    }

    public static void main(String[] args) {
        {
             bank obj1=new bank();
             obj1.deposit(2000);
             obj1.withdraw(3000);
             obj1.get();
        }
    }
}