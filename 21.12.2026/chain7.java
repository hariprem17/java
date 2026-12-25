class student
{
    static int id=100;
    String name;
    int age;
    student(){
       this("guest"+ ++id,18);
    }
    student(String name)
    {
       this(name,18);
    }
    student(String name,int age)
    {
       this.name=name;
       this.age=age;
       System.out.println(name+":"+age);
    }
}
class Main
{
    public static void main(String[]args)
    {
        student s1=new student();
        student s2=new student();
        student s3=new student();
        student s4=new student("hari");
        student s5=new student("hari",19);
    }
}