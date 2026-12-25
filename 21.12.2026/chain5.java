class account{

    int accountno;
    int balance;
    account(int accountno,int balance)
    {
        this(balance);
        this.accountno=accountno;
    }
    account(int balance)
    {
        this.balance=balance;
    }

    void display()
    {
        System.out.println(accountno+":"+balance);
    }
}
class saving extends account
{
    int interest;
    saving(int accountno,int balance,int interest)
    {
        super(accountno,balance);
        this.interest=interest;
    }

    void display()
    {
        super.display();
        System.out.println(interest);
    }
}
class Main{
    public static void main(String[]args)
    {
        saving s1=new saving(2027,200000,3);
        s1.display();
    }
}