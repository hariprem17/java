class company{
    int empid;
    String name;
    private int salary;

    company(int empid,String name,int salary)
    {
        this.empid=empid;
        this.name=name;
        this.salary=salary;
    }

    void set(int salary,boolean hr)
    {
        if(hr==true)
        {
        if(salary<10000)
        {
            System.out.println("salary less than");
        }
        else{
            this.salary=salary;
        }
        }
        else
        {
            System.out.println("emp cannot access");
        }

    }

    void get()
    {
        System.out.println(name+":"+empid+":"+salary);
    }
    void getsal(company e)
    {
        System.out.println(e.salary);
    }
    
}
class hr{

    void set(company e,int salary,boolean hr)
    {
        e.set(salary,hr);
    }
}

class Main{
    public static void main(String[]args)
    {
        company e1=new company(19,"hariprem",200000);
        e1.get();
        e1.getsal(e1);

        hr h1=new hr();
        h1.set(e1,500000,true);
        e1.getsal(e1);

        e1.set(1000000,false);
        e1.getsal(e1);
        

    }
}