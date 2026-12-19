class person{
    String name;
    int age;
    person(String name,int age)
    {
        this.name=name;
        this.age=age;
    }

    void display()
    {
        System.out.println(name+":"+age);
    }
}
class student extends person{
    int roll;
    String dep;
    student(String name,int age,int roll,String dep)
    {
        super(name,age);
        this.roll=roll;
        this.dep=dep;
    }
    void display()
    {
        super.display();
        System.out.println(roll+":"+dep);
    }
}
class grad extends student{
    int cgpa;
    grad(String name,int age,int roll,String dep,int cgpa)
    {
        super(name,age,roll,dep);
        this.cgpa=cgpa;
    }
    void display()
    {
        String gradee;
        super.display();
        if(cgpa>8.5)
        {
            gradee="dist";
        }
        else if(cgpa>7 && cgpa<8.5)
        {
            gradee="fisrt class";
        }
        else
        {
            gradee="pass";
        }
        System.out.println(cgpa+":"+gradee);
    }
}
class Main{
    public static void main(String[]args)
    {
        student s1=new student("haree",19,10,"Cse");
        s1.display();
        grad g1=new grad("arthee",20,10,"dia",10);
        g1.display();
    }
}