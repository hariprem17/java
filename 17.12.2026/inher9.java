class product{
    int id;
    String name;
    int price;
    product(int id,String name,int price)
    {
        this.id=id;
        this.name=name;
        this.price=price;
    }

    void display()
    {
        System.out.println(id+":"+name+":"+price);
    }
}
class elec extends product{
    int war;
    String brand;
    elec(int id,String name,int price,int war,String brand)
    {
        super(id,name,price);
        this.war=war;
        this.brand=brand;
    }
    void display()
    {
        super.display();
        System.out.println(war+":"+brand);
    }
}
class smart extends elec{
    int ram;
    int sto;
    int bat;
    smart(int id,String name,int price,int war,String brand,int ram,int sto,int bat)
    {
        super(id,name,price,war,brand);
        this.ram=ram;
        this.sto=sto;
        this.bat=bat;
    }
    void display()
    {
        super.display();
        int final1=price+((price*18)/100);
        System.out.println(ram+":"+sto+":"+bat+":"+final1);;
    }

}
class Main{
    public static void main(String[]args)
    {
       smart s1=new smart(1,"realme12",50000,1,"realme",24,512,6000);
       s1.display();
       elec e1=new elec(2,"fridge",60000,4,"samsung");
       e1.display();
    }
}