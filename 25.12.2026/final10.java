class ticket
{
    private String name;
    final int train;
    final int seat;
    final int fare;

    ticket(String name,int train,int seat)
    {
        this.name=name;
        this.train=train;
        this.seat=seat;
        this.fare=200;
    }

    void setname(String name)
    {
        this.name=name;
    }
    void display()
    {
        System.out.println(name+":"+train+":"+seat+":"+fare);
    }
}
class Main
{
    public static void main(String[]args)
    {
        ticket t1=new ticket("hari",26064,12);
        t1.display();
        t1.setname("haree");
        t1.display();
    }
}