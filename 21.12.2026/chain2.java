class student{

    student()
    {
       this("haree");
       System.out.print(1);
    }
    student(String name)
    {
        this("haree",19);  
        System.out.print(2);
    }
    student(String name,int age)
    {
        System.out.print(3);
    }
}
class Main{
    public static void main(String[]args)
    {
        student s1=new student();
    }
}