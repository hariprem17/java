class animal
{
    final void sound()
    {
        System.out.println("sounds...");
    }
}
class dog 
{
    void sound()
    {
        System.out.println("barks");
    }
}
class Main
{
    public static void main(String[]args)
    {
        dog a1=new dog();
        a1.sound();
    }
}