interface father
{
   int a=5;
   void drive();
}
interface mother
{
   void cook();
}
class child implements father,mother
{
    public void drive()
    {
        System.out.println("child can drive");
    }
    public void cook()
    {
        System.out.println("child can cook");
    }

}
class Main{
    public static void main(String[]args)
    {
        child c1=new child();
        c1.drive();
        c1.cook();
    }
}