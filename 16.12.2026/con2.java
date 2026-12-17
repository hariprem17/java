class Bank{
    String name;
    int bal;
    Bank()
    {
        this.name="haree";
        this.bal=10000;
    }
    
    void deposit(int amount)
    {
        bal=bal+amount;
        System.out.println(bal);
    }

    public static void main(String[] args) {
        Bank obj=new Bank();
        obj.deposit(5000);
    }


}