class emp
{
    static final int tax=3;

    void salary(int salary)
    {
        int salary1=salary-((salary*tax)/100);
        System.out.println("tax for salary is:"+tax+"% take away:"+salary1);
    }
}
class Main
{
    public static void main(String[]args)
    {
        emp e1=new emp();
        e1.salary(500000);
        emp e2=new emp();
        e2.salary(200000);
    }
}