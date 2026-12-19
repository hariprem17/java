class employee{
    String name="haree";
    int salary=20000;

    void display()
    {
       System.out.println(name+":"+salary);
    }
}
class Manager extends employee{
    String dep="data management";
    void displaydep()
    {
        System.out.println(dep);
    }
}

class Main{
    public static void main(String[]args)
    {
      Manager obj=new Manager();
      obj.display();
      obj.displaydep();
    }
}