class person{
    String name;
    int age;
    String gender;
    person(String name,int age,String gender)
    {
        this.name=name;
        this.age=age;
        this.gender=gender;
    }
    void display()
    {
        System.out.println(name+":"+age+":"+gender);
    }
}
class doctor extends person{
    String spe;
    int salary;
    doctor(String name,int age,String gender,String spe,int salary)
    {
        super(name,age,gender);
        this.spe=spe;
        this.salary=salary;
    }

    void display()
    {
        super.display();
        System.out.println(spe+":"+salary);
    }
}
class Main{
    public static void main(String[]args)
    {
        doctor d1=new doctor("haree",19,"Male","Eye specialist",5000);
        d1.display();
        
    }
}