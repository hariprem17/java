interface recording
{
    void record1();
}
interface measure
{
    void measure();
}
interface connect
{
    void connect();
}
class equip implements recording,measure,connect
{
    public void record1()
    {
        System.out.println("recording...");
    }
    public void measure()
    {
        System.out.println("measuring...");
    }
    public void connect()
    {
        System.out.println("connected");
    }
}
class Main{
    public static void main(String[]args)
    {
        equip e1=new equip();
        e1.record1();
        e1.measure();
        e1.connect();
    }
}