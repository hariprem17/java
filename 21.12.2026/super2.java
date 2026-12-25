class emp{
    int salary=30000;

    void display()
    {
        System.out.println("employee salary: "+salary);

    }
}
class Manager extends emp{
    int salary=60000;

    void showsalary()
    {
        super.display();
        System.out.println("Manager salary :"+salary);
    }
}
class Main{
    public static void main(String[]args)
    {
        Manager m1=new Manager();
        m1.showsalary();
    }
}