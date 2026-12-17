class student{
    String name;
    int age;
    String dep;

    student(String name,int age,String dep)
    {
        this.name=name;
        this.age=age;
        this.dep=dep;
    }

    void display()
    {
        System.out.println(name);
        System.out.println(age);
        System.out.println(dep);
    }

    public static void main(String[]args)
    {
       student o1=new student("aa",1,"zz");
       o1.display();

    }
}