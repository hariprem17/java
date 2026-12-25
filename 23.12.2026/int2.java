interface fitness{
    void tracksteps();
}
interface heart{
    void heartrate();
}
class watch implements fitness,heart
{
    public void tracksteps()
    {
        System.out.println("tracking..");
    }

    public void heartrate()
    {
        System.out.println("heartrate...");
    }
}
class Main{
    public static void main(String[]args)
    {
        watch w1=new watch();
        w1.tracksteps();
        w1.heartrate();
    }
}