class emp{
    private int salary;

    public void set(int salary)
    {
        if(salary>0)
        {
            this.salary=salary;
        }
        else
        {
            System.out.println("salary cant negative");
        }
    }

    public void get()
    {
        System.out.println(salary);
    }
}
class Main{
    public static void main(String[]args)
    {
        emp e1=new emp();
        e1.set(20000);
        e1.get();
    }
}