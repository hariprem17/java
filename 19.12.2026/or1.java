class emp{
    int empid;
    String name;
    emp(int empid,String name)
    {
        this.empid=empid;
        this.name=name;
    }

    protected void calculate()
    {
        System.out.println(empid+":"+name);
    }
}
class per extends emp{
      int sal;
      per(int empid,String name)
      {
         super(empid,name);
         this.sal=50000;
      }

      protected void calculate()
      {
        super.calculate();
        System.out.println(sal);
      }
}
class con extends emp{
    int days;
    int wage;
    con(int empid,String name,int days)
    {
        super(empid,name);
        this.days=days;
        this.wage=300;
    }

    protected void calculate()
    {
        super.calculate();
        System.out.println(days*wage);
    }
}
class intern extends emp{
    int sal;
    intern(int empid,String name)
    {
        super(empid,name);
         this.sal=21000;
    }

    protected void calculate()
    {
        super.calculate();
        System.out.println(sal);
    }
}
class Main{
    public static void main(String[]args)
    {
        emp e1=new per(2001,"hari");
        e1.calculate();
        emp e2=new con(3001,"haree",25);
        e2.calculate();
        emp e3=new intern(4001,"hariprem");
        e3.calculate();
    }
}