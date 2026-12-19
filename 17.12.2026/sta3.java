class org{
    static int empid=1000;
    int id;
    static int count;
    String name;
    int salary;
    org(String name,int salary)
    {
        this.empid=empid+1;
        this.id=empid;
        this.name=name;
        this.salary=salary;
        count++;
    }

    void display()
    {
        System.out.println(id+":"+name+":"+salary);
    }

    static void count()
    {
        System.out.println(org.count);
    }
}
class Main{
    public static void main(String[]args)
    {
        org e1=new org("hari",1000);
        
        org e2=new org("haree",3000);
       
        org e3=new org("arjun",2000);
        
        org e4=new org("balaji",5000);
        
        e1.display();
         e2.display();
         e3.display();
         e4.display();

        org.count();

    }
}