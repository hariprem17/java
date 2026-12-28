abstract class home
{
    abstract void on();
    abstract void off();
}
class light extends home
{
    private int brightness=50;

    void setbrightness(int brightness)
    {
        this.brightness=brightness;
    }
    void on()
    {
        System.out.println("lights on");
    }
    void off()
    {
        System.out.println("lights off");
    }
    void getbrightness()
    {
        System.out.println("brightness:"+brightness);
    }
}
class Main
{
    public static void main(String[]args)
    {
        light l1=new light();
        l1.on();
        l1.getbrightness();
        l1.off();
        l1.setbrightness(70);
        l1.getbrightness();
    }
}