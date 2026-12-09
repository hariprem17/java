class Main{
    int amount,time;
    int SI;
    Main(int amount,int time)
    {
        this.amount=amount;
        this.time=time;
    }

    void calculate()
    {
        SI=(amount*5*time)/100;
    }

    void display()
    {
        System.out.println(amount+SI);
    }
    public static void main(String[]args)
    {
        int amount=1000;
        int time=5;
        Main obj=new Main(amount,time);
        obj.calculate();
        obj.display();
    }
}