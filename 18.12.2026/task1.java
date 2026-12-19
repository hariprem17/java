class a{
    void display()
    {
        System.out.println("a");
    }
}
class b extends a{
    void display()
    {
        System.out.println("b");
    }
}
class Main{
    public static void main(String[]args)
    {
        a obj=new b();
        obj.display();
    }
}