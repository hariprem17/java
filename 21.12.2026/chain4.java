class mobile
{
    String brand;
    int price;
    mobile()
    {
        this("unknown",0);
    }
    mobile(String brand)
    {
        this(brand,0);
    }
    mobile(String brand,int price)
    {
        this.brand=brand;
        this.price=price;
    }

    void display()
    {
        System.out.println(brand+":"+price);
    }
}
class Main{
    public static void main(String[]args)
    {
        mobile m1=new mobile();
        mobile m2=new mobile("iphone");
        mobile m3=new mobile("iphone",100000);

        m1.display();
        m2.display();
        m3.display();
    }
}