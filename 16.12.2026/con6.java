class Main{

    String name;
    int sal;
    Main(String name,int sal)
    {
        this.name=name;
        this.sal=sal;
    }

    void cal(Main a,Main b)
    {
        if(this.sal>b.sal)
        {
            System.out.println(a.name);
        }
    }
    public static void main(String[]args)
    {
         Main a=new Main("haree",3);
         Main b=new Main("hari",2);

         a.cal(a,b);
         
    }
}