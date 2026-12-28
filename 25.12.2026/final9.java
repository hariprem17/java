class product
{
    final int code;
    static int codee=000;
    private String name;
    private int price;

    product(String name,int price)
    {
        this.code=++codee;
        this.name=name;
        this.price=price;
    }

    void setname(String name)
    {
        this.name=name;
    }
    void setprice(int price)
    {
        this.price=price;
    }
    void display()
    {
        System.out.println(code+":"+name+":"+price);
    }
}
class Main
{
    public static void main(String[]args)
    {
        product p1=new product("jimjam",10);
        p1.display();
        p1.setname("JIM JAM");
        p1.setprice(20);
        p1.display();
    }
}