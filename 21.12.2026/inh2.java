interface camera
{
    void takephoto();
}
interface musicplayer
{
    void playmusic();
}
class mobile implements camera,musicplayer
{
    public void takephoto()
    {
        System.out.println("takes photo");
    }
    public void playmusic()
    {
        System.out.println("plays music");
    }
}
class Main{
    public static void main(String[]args)
    {
        mobile m1=new mobile();
        m1.takephoto();
        m1.playmusic();
    }
}