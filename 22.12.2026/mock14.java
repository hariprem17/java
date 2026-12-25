class parent
{
    
    parent(String paname,int paage)
    {
         System.out.println(paname+":"+paage);
    }

}
class child extends parent
{
    child(String paname,int paage,String name,int age)
    {
        super(paname,paage);
        System.out.println(name+":"+ age);
    }
}
class Main{
    public static void main(String[]args)
    {
        child c1=new child("tom",44,"jerry",12);
    }
}