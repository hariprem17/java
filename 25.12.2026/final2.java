class student
{
    int age=20;
}
class Main
{
    public static void main(String[]args)
    {
        final student s1=new student();
        s1.age=25;
        System.out.println(s1.age);
        student s2=new student();
        //s1=s2;
        System.out.println(s2.age);
    }
}