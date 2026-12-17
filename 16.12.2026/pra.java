class Main{

    String name;

    Main(String name)
    {
        this.name=name;
    }

    void change(Main obj3)
    {
        obj3.name="nithin";
    }

    public static void main(String[]args)
    {
         Main obj1=new Main("haree");
         Main obj2=new Main("hari");
         
         obj2.change(obj2);
         System.out.println(obj2.name);


    }
}