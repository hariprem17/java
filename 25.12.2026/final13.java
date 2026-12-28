class bank
{
    String name;
    int accno;

    bank(String name,int accno)
    {
        this.name=name;
        this.accno=accno;
    }

    final void status()
    {
        System.out.println(name+":"+accno);
    }
}
class saving extends bank
{
    saving(String name,int accno)
    {
        super(name,accno);
    }
}
class current extends bank
{
    current(String name,int accno)
    {
        super(name,accno);
    }
}
class Main
{
    public static void main(String[]args)
    {
        saving s1=new saving("haree",7207);
        s1.status();
    }
}