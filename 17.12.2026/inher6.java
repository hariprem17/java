class a{
    a()
    {
        System.out.println("a");
    }
}
class b extends a{
    b()
    {
        System.out.println("b");
    }
}
class Main{
    public static void main(String[]args)
    {
        b obj=new b();
    }
}