class person{
    person(String name)
    {
        System.out.println(name);
    }
}
class child extends person{
    String sname;
    String name;
    child(String sname,String name)
    {
        super(name);
        this.sname=sname;
        System.out.println(sname+":"+name);
    }
}
class Main{
    public static void main(String[]args)
    {
        child c1=new child("john","bolu");
    }
}