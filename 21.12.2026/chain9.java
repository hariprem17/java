class emp{
    
    static int id=1000;
    String name;
    int salary;
    String dep;

    emp()
    {
        this("guest"+ ++id ,15000,"unknown");
    }
    emp(String name)
    {
        this(name,15000,"unknown");
    }
    emp(String name,int salary)
    {
        this(name,salary,"unknown");
    }
    emp(String name,int salary,String dep)
    {
        this.name=name;
        this.salary=salary;
        this.dep=dep;
        System.out.println(name+":"+salary+":"+dep);
    }

}
class Main{
    public static void main(String[]args)
    {
        emp e1=new emp();
        emp e2=new emp();
        emp e3=new emp();
        emp e4=new emp("hari");
        emp e5=new emp("haree",200000);
        emp e6=new emp("hariprem",1200000,"SDE");
    }
}