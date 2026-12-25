interface student
{
    void student2();
}
class student1 implements student
{
    public void student2()
    {
        System.out.println("hari");
    }
}
class Main{
    public static void main(String[]args)
    {
        student1 s1=new student1();
        s1.student2();
    }
}