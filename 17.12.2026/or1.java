class animal{
    void sound()
    {
        System.out.println("animal sound");
    }
}
class dog extends animal
{
    void sound()
    {
        System.out.println("dog barks");
    }
}
class Main{
    public static void main(String[]args)
    {
        dog d1=new dog();
        d1.sound();
    }
}