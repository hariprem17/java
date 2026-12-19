class product{
    private String productName;
    private int price;

    product()
    {
        this.productName="laptop";
        this.price=10000;
    }
    
    void set(int price)
    {
        if(price>0)
        {
        this.price=price;
        }
    }

    void get()
    {
        System.out.println(productName);
        System.out.println(price);
    }

    public static void main(String[] args) {
        product obj=new product();
        obj.set(20000);
        obj.get();
    }

}