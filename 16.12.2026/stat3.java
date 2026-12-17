class Main{

    String name;
    static String college;

    Main(String name)
    {
        this.name=name;
        this.college="HICET";
    }

    static void display(Main obj)
    {
        System.out.println(obj.name+":"+college);
    } 
    public static void main(String[]args)
    {

      Main obj1=new Main("haree");
      Main obj2=new Main("hari");
      Main.display(obj2);
    }
}