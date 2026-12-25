class a{

    a()
    {
        this(500);
        System.out.println("default");
    }
    a(int a)
    {
        System.out.println(a);
    }
}
class Main
{
  public static void main(String[]args)
  {
     a b=new a();
  }
}