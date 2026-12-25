interface control{
    String name="hari";
    void light();
    void temp();
    void security();
}
class house implements control
{
    public void light()
    {
        System.out.println("light contol");
    }
    public void temp()
    {
        System.out.println("temprature contol");
    }
    public void security()
    {
        System.out.println("security management");
    }
}
class Main{
    public static void main(String[]args)
    {
        control c1=new house();
        c1.light();
        c1.temp();
        c1.security();
    }
}