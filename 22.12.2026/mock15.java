class vehicle
{
    String name;
    int price;
    vehicle(String name,int price)
    {
       this.name=name;
       this.price=price;
    }
}
class car extends vehicle
{
    String fuel;
    car(String name,int price,String fuel)
    {
        super(name,price);
        this.fuel=fuel;
    }

    void display()
    {
        System.out.println(name+":"+price+":"+fuel);
    }
}
class Main
{
    public static void main(String[]args)
    {
        car c1=new car("bmw",3000000,"petrol");
        c1.display();
    }
}