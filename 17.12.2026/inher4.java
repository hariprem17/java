class bank{
    int accno;
    int bal;
    bank(int accno,int bal)
    {
        this.accno=accno;
        this.bal=bal;
    }
    void display()
    {
    System.out.println(accno+":"+bal);
    }
}
class saving extends bank{
    int intrest;
    saving(int accno,int bal,int intrest)
    {
        super(accno,bal);
        this.intrest=intrest;
    }

    void calculate()
    {
        int totbal=bal+((bal*intrest)/100);
        super.display();
        System.out.println(totbal);
    }
}
class Main{
    public static void main(String[]args)
    {
        saving s1=new saving(123,5000,6);
        s1.calculate();
    }
}