class vehicle
{
    int reg;
    String name;
    vehicle(int reg,String name)
    {
        this.reg=reg;
        this.name=name;
    }
    final void info()
    {
        System.out.println("car service:"+reg+":"+name);
    }
}
class car extends vehicle
{
    
    car(int reg,String name)
    {
       super(reg,name);
    }

    
}
class bike extends vehicle
{
    bike(int reg,String name)
    {
        super(reg,name);
    }

    
}
class Main
{
    public static void main(String[]args)
    {
        bike b1=new bike(123,"haree");
        b1.info();
    }
}