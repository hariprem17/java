class company{
    int id;
    String name;
    private int price;
    private int stock;
    company(int id,String name,int price,int stock)
    {
        this.id=id;
        this.name=name;
        this.price=price;
        this.stock=stock;
    }

    void get()
    {
        System.out.println(id+":"+name+":"+price+":"+stock);
    }

    void setprice(int price){
        this.price=price;
    }
    void setstock(int stock)
    {
        this.stock=this.stock+stock;
    }

    void purchase(company obj,int stock)
    {
        obj.stock=obj.stock-stock;
        System.out.println("sucess");
    }
}
class Main{
    public static void main(String[]args)
    {
        company c1=new company(29,"chair",1900,3);
        c1.get();
        c1.setstock(4);
        c1.setprice(2000);
        c1.get();
        c1.purchase(c1,5);
        c1.get();
    }
}