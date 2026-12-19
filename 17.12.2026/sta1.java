class student{
    String name;
    int id;
    private static int count;
    student(int id,String name)
    {
       this.id=id;
       this.name=name;
       count++;
    }

    static int getcount()
    {
        return count;
    }
    
    void display()
    {
        System.out.println(id+":"+name);
    }
    static void count()
    {
        System.out.println(count);
    }
}
class admin{

    void display()
    {
        System.out.println(student.getcount());
    }
}
class Main{
    public static void main(String[]args)
    {
        student s1=new student(1,"hari");
        student s2=new student(2,"haree");
        student s3=new student(3,"arjun");
        student s4=new student(4,"balaji");
        admin a1=new admin();
        s1.display();
        s2.display();
        s3.display();
        s4.display();
        student.count();
        a1.display();
        
    }
}