class student{
    String name;
    int age;
    student()
    {
        this("hari");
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
class Main{
    public static void main(String[]args)
    {
        student s1=new student();
    }
}