class account
{
    static int id=100;
    static int pass=1000;
    String name;
    String password;
    account()
    {
        this("guest"+ ++id,"pass"+ ++pass);
    }
    account(String name)
    {
        this(name,"pass"+ ++pass);
    }
    account(String name,String pass)
    {
        this.name=name;
        this.password=pass;
        System.out.println(name+":"+password);
    }
}
class Main{
    public static void main(String[]args)
    {
        account a1=new account();
        account a2=new account();
        account a3=new account();
        account a4=new account();
        account a5=new account("haree");
        account a6=new account("hariprem","hari1234");;

    }
}