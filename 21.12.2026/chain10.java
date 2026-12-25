class vehicle
{
    String brand;
    int year;
    vehicle(String brand,int year)
    {
        this.brand=brand;
        this.year=year;
    }
}
class car extends vehicle{
    String fuel;
    car(String brand,int year,String fuel)
    {
        super(brand,year);
        this.fuel=fuel;
    }
    
    void display()
    {
        System.out.println(brand+":"+year+":"+fuel);
    }
    
}
class Main{
    public static void main(String[]args)
    {
        car c1=new car("bmw",2023,"petrol");
        c1.display();
    }
}