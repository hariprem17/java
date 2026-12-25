class product{
    static int id=1000;
    String name;
    int price;

    product()
    {
        this("product"+ ++id + 0);
    }
    product(String name)
    {
        this(name,0);
    }
    product(String name,int price)
    {
        this.name=name;
        this.price=price;
        System.out.println(name+":"+price);
    }
}
class Main{
    public static void main(String[]args)
    {
        product p1=new product();
         product p2=new product("britania");
          product p3=new product("jim jam",10);
    }
}