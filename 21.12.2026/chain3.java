class emp
{
    String name;
    int age;
    emp()
    {
        this("unknown",0);
    }
    emp(int age)
    {
        
        this("unknown",age);
    }
    emp(String name,int age)
    {
        this.name=name;
        this.age=age;
    }

    void display()
    {
        System.out.println(name+":"+age);
    }
}
class Main{
    public static void main(String[]args)
    {
        emp e1=new emp();
        emp e2=new emp(19);
        emp e3=new emp("haree",19);

        e1.display();
        e2.display();
        e3.display();


    }
}