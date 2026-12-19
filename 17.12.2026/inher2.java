class emp{
    int empid;
    int salary;
    emp()
    {
        this.empid=0;
        this.salary=0;
    }
    emp(int empid,int salary)
    {
        this.empid=empid;
        this.salary=salary;
    }

    void display(){
        System.out.println(empid+":"+salary);
    }
}
class manager extends emp{
    int bonus;
    int size;
    manager()
    {
        super();
        this.bonus=0;
        this.size=0;
    }
    manager(int empid,int salary,int bonus,int size)
    {
        super(empid,salary);
        this.bonus=bonus;
        this.size=size;
    }
    void display1(){
        int totalsal=salary+((bonus*salary)/100);
        System.out.println(empid+":"+salary+":"+totalsal+":"+size);
    }
}
class Main{
    public static void main(String[]args)
    {
        emp e1=new emp();
        e1.display();
        emp e2=new emp(2,5000);
        e2.display();
        manager m1=new manager();
        m1.display1();
        manager m2=new manager(3,6000,5,6);
        m2.display1();
    }
}