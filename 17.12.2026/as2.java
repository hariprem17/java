class Main{
    public String name="haree";
    int salary=19;
    private int id=10;

    void display()
    {
        System.out.println(name+":"+salary+":"+id);
    }
}
class Main1{

    public static void main(String[]args)
    {
        Main obj=new Main();
        obj.display();
        System.out.println(obj.name);
        System.out.println(obj.salary);
        

    }
}