class exam{
    private int id;
    String name;
    exam(int id,String name)
    {
        this.id=id;
        this.name=name;
    }

    void calculate()
    {
        System.out.println(id+":"+name);
    }
}
class theory extends exam{
    int written,internal;
    theory(int id,String name,int written,int internal)
    {
         super(id,name);
         this.written=written;
         this.internal=internal;
    }

    void calculate()
    {
        super.calculate();
        System.out.println("marks:"+((written*80)/100+(internal*20)/100));
    }
}
class Main{
    public static void main(String[]args)
    {
        exam e1=new theory(7207,"haree",90,80);
        e1.calculate();
    }
}