class Main{

    int age=18;
}
class name extends Main{

    void display()
    {
    System.out.println(age);
    }
}
class Main1{
    public static void main(String[]args)
    {
       name obj=new name();
       obj.display();
       
    }
}