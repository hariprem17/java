class bank{
    static int interest=6;
    int accno;
    int bal;
    bank(int accno,int bal)
    {
        this.accno=accno;
        this.bal=bal;
    }
    
    static void interest(int interest)
    {
        bank.interest=interest;
    }
    
    void display()
    {
        System.out.println(accno+":"+bal);
    }
    static void calculate(bank c3)
    {
        int balance=c3.bal+((interest*c3.bal)/100);
        System.out.println(balance);
    }
}
class Main{
    public static void main(String[]args)
    {
        bank c1=new bank(1,1000);
        bank c2=new bank(2,2000);
        
        bank.calculate(c1);
        bank.calculate(c2);

        //new interest
        bank.interest(10);

        bank.calculate(c1);
        bank.calculate(c2);


        bank c3=new bank(3,3000);
        bank.calculate(c3);
        
    }
}