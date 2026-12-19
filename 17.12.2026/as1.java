class student{
    public String name="haree";
    private int age=19;

    void display()
    {
        System.out.println(name+":"+age);
    }
    public static void main(String[]args)
    {
         student obj=new student();
         obj.display();
    }
}