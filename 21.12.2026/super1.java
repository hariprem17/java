class parent{
    String name="hari";
}
class child extends parent
{
    String name="haree";
    void display()
    {
     System.out.println(name);
     System.out.println(super.name);
    }
}
class Main
{
    public static void main(String[]args)
    {
        child c1=new child();
        c1.display();
    }
}