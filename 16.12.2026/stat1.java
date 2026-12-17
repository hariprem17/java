class Main{

    String name="haree";
    static String college="hicet";

    static void display(Main obj)
    {
    
        System.out.println(obj.name+":"+college);
    } 
    public static void main(String[]args)
    {
      Main obj1=new Main();
      obj1.display(obj1);


    }
}