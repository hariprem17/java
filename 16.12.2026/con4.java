class Main{

    String name;
    int amount;
    Main(String name,int amount)
    {
        this.name=name;
        this.amount=amount;
    }

    void change(Main obj2)
    {
         obj2.name="java";
         this.amount=500;
    }


    public static void main(String[]args)
    {
      Main obj=new Main("hari",200);
      Main obj1=new Main("harish",300);
      
      obj.change(obj1);
      System.out.println(obj.name);
      System.out.println(obj.amount);
      System.out.println(obj1.name);
      System.out.println(obj1.amount);
    }
}
