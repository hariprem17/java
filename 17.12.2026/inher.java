class animal
{
    String name="dog";

    void eat()
    {
        System.out.println("meat");
    }
}
class dog extends animal{
    void bark()
    {
        System.out.println("bow");
    }
}

class Main{
    public static void main(String[]args)
    {
        dog obj=new dog();
        obj.bark();
        obj.eat();
        System.out.println(obj.name);
    }
}