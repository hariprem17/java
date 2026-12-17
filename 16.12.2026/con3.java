class Main{
    String product;
    int price;
    Main(String product,int price)
    {
        this.product=product;
        this.price=price;
    }
    Main(String product)
    {
        this.product=product;
        this.price=1000;
    }

    void display()
    {
        System.out.println(product);
        System.out.println(price);
    }
    public static void main(String[]args)
    {
       Main obj=new Main("laptop",20000);
       Main obj1=new Main("mouse");
       obj.display();
       obj1.display();
    }
}