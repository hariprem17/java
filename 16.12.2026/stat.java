class Main{

    String name="hari";
    static String college="Hicet";
}
class Main1{
    public static void main(String[]args)
    {
         Main obj1=new Main();
         Main obj2=new Main();

         obj1.college="ABC";
         obj2.college="CBA";
         System.out.println(obj1.college);
    }
}