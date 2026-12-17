class emp{

    String name;
    int salary,id;
    emp(String name,int salary,int id)
    {
        this.name=name;
        this.salary=salary;
        this.id=id;
    }

    void display()
    {
        System.out.println(name);
        System.out.println(salary);
        System.out.println(id);
    }
    public static void main(String[]args)
    {
        emp obj=new emp("hari",20000,15);
        obj.display();

    }
}