interface audio
{
    void audio();
}
interface vedio
{
    void vedio();
}
class premium implements audio,vedio
{
    public void audio()
    {
        System.out.println("audio playback");
    }
    public void vedio()
    {
        System.out.println("vedio playback");
    }
    void dowload()
    {
        System.out.println("dowload content");
    }
}
class Main
{
    public static void main(String[]args)
    {
        premium p1=new premium();
        p1.audio();
        p1.vedio();
        p1.dowload();
    }
}