class uni{
    String name;
    int id;
    uni(String name,int id)
    {
        this.name=name;
        this.id=id;
    }
    void display(){

    System.out.println(name+":"+id);
    }
}
class student extends uni{
    String dep;
    double cgpa;
    student(String name,int id,String dep,double cgpa)
    {
        super(name,id);
        this.dep=dep;
        this.cgpa=cgpa;
    }
    void display1(){
    super.display();
    System.out.println(dep+":"+cgpa);
    }
}
class prof extends uni{
    int salary;
    String subject;
    prof(String name,int id,int salary,String subject)
    {
        super(name,id);
        this.salary=salary;
        this.subject=subject;
    }
    void display2()
    {
        super.display();
        System.out.println(salary+":"+subject);
    }
}
class Main{
    public static void main(String[]args)
    {
        student s1=new student("hari",10,"Cse",9.2);
        prof p1=new prof("haree",60,200000,"maths");
        s1.display1();
        p1.display2();
    }
}